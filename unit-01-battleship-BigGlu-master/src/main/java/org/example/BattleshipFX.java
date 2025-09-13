package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class BattleshipFX extends Application {
    private final int ROWS = 10;
    private final int COLS = 10;
    private final int OFFSETX = 10;
    private final int OFFSETY = 10;
    private final int PREFERRED_WIDTH = 200;
    private final int PREFERRED_HEIGHT = 200;

    private Canvas enemyFleetCanvas;
    private Canvas myFleetCanvas;
    private VBox layout;
    private Label myFleet;
    private Label enemyFleet;
    private int[][] filledRects = new int[ROWS][COLS]; //0: no shot, 1: miss, 2: hit
    private Ocean enemyShips = new Ocean();

    public static void main(String[] args) {
        Application.launch(args);
    }

    public BattleshipFX() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                filledRects[i][j] = 0;
            }
        }
    }

    public void start(Stage stage) {
        // Create the Canvas
        // A custom class has been created so that it can be resized
        enemyFleetCanvas = new ResizableCanvas(PREFERRED_WIDTH, PREFERRED_HEIGHT);
        myFleetCanvas = new ResizableCanvas(PREFERRED_WIDTH, PREFERRED_HEIGHT);

        enemyShips.placeAllBoats(); //place enemy boats

        // Fill in the blank grids
        draw();
        enemyFleet = new Label("Shots fired at enemy");
        myFleet = new Label("Shots fired at my fleet");

        // Dynamically set a layout to keep everything vertically aligned.
        layout = new VBox(enemyFleet, enemyFleetCanvas, myFleet, myFleetCanvas);
        layout.setAlignment(Pos.CENTER);
        VBox.setVgrow(enemyFleet, Priority.ALWAYS);
        VBox.setVgrow(myFleet, Priority.ALWAYS);
        layout.setFillWidth(true);

        // Create the Scene
        Scene scene = new Scene(layout);
        // Add the Scene to the Stage
        stage.setScene(scene);
        // Set the Title of the Stage
        stage.setTitle("Battleship");
        // Display the Stage
        stage.show();

        TextInputDialog dialog = new TextInputDialog(); //user name box
        dialog.setTitle("Name");
        dialog.setHeaderText("Enter your name");
        dialog.showAndWait();
        String text = dialog.getEditor().getText();
        System.out.println(text);
        stage.setTitle(text + "'s Battleship");

        stage.show();

        


        // Call a method to handle clicking the mouse
        enemyFleetCanvas.setOnMouseClicked(event -> enemyFleetOnClick(event.getX(), event.getY()));
    }

    private void enemyFleetOnClick(double x, double y) {
        // Calculate the corresponding row and column based on the x and y coordinates
        int row = (int) ((y - OFFSETY) / ((enemyFleetCanvas.getHeight() - 2 * OFFSETY) / ROWS));
        int col = (int) ((x - OFFSETX) / ((enemyFleetCanvas.getWidth() - 2 * OFFSETX) / COLS));

        if (row >= 0 && row < ROWS && col >= 0 && col < COLS) {
            Position shotPosition = new Position(row, col);

            try {
                //shoot at spot
                enemyShips.shootAt(shotPosition);
                boolean isHit = enemyShips.hit(shotPosition);

                if (isHit) {
                    filledRects[row][col] = 2; //mark the cell as a hit
                } else {
                    filledRects[row][col] = 1; //mark the cell as a miss
                }

                draw(); //redraw the updated grid

                if (enemyShips.allSunk()) { //victory pop up
                    Stage victory = new Stage();
                    victory.setTitle("Game Over");
                    VBox layout = new VBox(new Label("All ships have been sunk!\nYou win!"));
                    layout.setAlignment(Pos.CENTER);
                    victory.setScene(new Scene(layout, 200, 75));
                    victory.initModality(Modality.APPLICATION_MODAL);
                    victory.showAndWait();
                }
                

                
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void draw() {
        GraphicsContext gc = enemyFleetCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, enemyFleetCanvas.getWidth(), enemyFleetCanvas.getHeight());
        gc = myFleetCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, myFleetCanvas.getWidth(), myFleetCanvas.getHeight());

        drawGrid(enemyFleetCanvas);
        fillRects(enemyFleetCanvas, filledRects, ROWS, COLS, enemyFleetCanvas.getWidth(), enemyFleetCanvas.getHeight(), OFFSETX, OFFSETY);
        drawGrid(myFleetCanvas);
    }

    public void drawGrid(Canvas c) {
        GraphicsContext gc = c.getGraphicsContext2D();
        gc.setStroke(Color.BLACK);
        for (int i = 0; i <= ROWS; i++) {
            gc.strokeLine(OFFSETX, i * (c.getHeight() - 2 * OFFSETY) / ROWS + OFFSETY, c.getWidth() - OFFSETX, i * (c.getHeight() - 2 * OFFSETY) / ROWS + OFFSETY);
        }
        for (int i = 0; i <= COLS; i++) {
            gc.strokeLine(i * (c.getWidth() - 2 * OFFSETX) / COLS + OFFSETX, OFFSETY, i * (c.getWidth() - 2 * OFFSETX) / COLS + OFFSETX, c.getHeight() - OFFSETY);
        }
    }

    //changed to allow different values in filledRects (0: no shot, 1: miss, 2: hit)
    public void fillRects(Canvas c, int[][] rects, int rows, int cols, double width, double height, double offsetX, double offsetY) {
        GraphicsContext gc = c.getGraphicsContext2D();

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                if (rects[y][x] == 0) {
                    // No shot taken, leave the cell empty
                    continue;
                } else if (rects[y][x] == 1) {
                    gc.setFill(Color.DARKGRAY); // Dark gray for misses
                    gc.fillRect(x * (width - 2 * offsetX) / cols + offsetX + gc.getLineWidth(),
                               y * (height - 2 * offsetY) / rows + offsetY + gc.getLineWidth(),
                               (width - 2 * offsetX) / cols - 2 * gc.getLineWidth(),
                               (height - 2 * offsetY) / rows - 2 * gc.getLineWidth());
                } else if (rects[y][x] == 2) {
                    gc.setFill(Color.RED); // Red for hits
                    gc.fillRect(x * (width - 2 * offsetX) / cols + offsetX + gc.getLineWidth(),
                               y * (height - 2 * offsetY) / rows + offsetY + gc.getLineWidth(),
                               (width - 2 * offsetX) / cols - 2 * gc.getLineWidth(),
                               (height - 2 * offsetY) / rows - 2 * gc.getLineWidth());
                }
            }
        }
    }

    class ResizableCanvas extends Canvas {
        public ResizableCanvas(double w, double h) {
            super(w, h);
            widthProperty().addListener(observable -> draw());
            heightProperty().addListener(observable -> draw());
        }

        public boolean isResizable() {
            return true;
        }

        public double prefWidth(double width) {
            return PREFERRED_WIDTH;
        }

        public double prefHeight(double height) {
            return PREFERRED_HEIGHT;
        }

        public void resize(double width, double height) {
            super.setWidth(width);
            super.setHeight(height);
        }

        public double minHeight(double width) {
            return 0;
        }

        public double maxHeight(double width) {
            return 1000;
        }

        public double minWidth(double height) {
            return 0;
        }

        public double maxWidth(double height) {
            return 1000;
        }
    }
}
