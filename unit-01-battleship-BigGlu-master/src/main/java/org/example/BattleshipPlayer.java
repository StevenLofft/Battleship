package org.example;
import java.util.Scanner;

public class BattleshipPlayer {
    private BattleshipGrid grid;
    private String playerName;

    public BattleshipPlayer() {
        playerName = null;
    }

    public void updateGrid(Position pos, boolean hit, char initial) {
        grid.shotAt(pos, hit, initial);
    }

    public BattleshipGrid getGrid() {
        return grid;
    }

    public void initializeGrid() {
        grid = new BattleshipGrid();
    }

    public String playerName() {
        return playerName;
    }

    public void startGame() {
        initializeGrid();
        if (playerName == null) {
            Scanner input = new Scanner(System.in);
            System.out.print("Welcome to Battleship!\nPlease enter your name: ");
            playerName = input.nextLine();
            System.out.println("Enjoy the game!");
        } 
        System.out.println();
        printGrid();
    }

    public Position shoot() {
        //printGrid();            //grid printed when shooting
        Position pos = null;
        do {
            if (pos != null) {
                System.out.println("Invalid position.");
            }
            pos = new Position();
        } while (pos.rowIndex() == -1 || pos.colIndex() == -1);
        return pos;
    }

    public String updatePlayer(Position pos, boolean hit, char initial, String boatName, boolean sunk, boolean gameOver, boolean tooManyTurns, int turns) {
        String output = "";
        updateGrid(pos, hit, initial); //update grid
        printGrid();
        output += "\nTurn #" + turns + ": Your shot at " + pos.toString() + " was a ";
        if (hit) {
            output += "hit.";
            if (boatName != null && !boatName.isEmpty()) {
                output += " You hit the " + boatName + "!";         //print turn, pos shot at, what you hit/sunk
                if (sunk) {
                    output += " You sunk the " + boatName + "!";
                }
            }
        } else {
            output += "miss.";
        }
        output += "\n";
        if (gameOver) {
            output += "All ships have been sunk.";
            output += "The game is over.";
        } else if (tooManyTurns) {
            output += "The game has gone on for too many turns.";
            output += "The game is over.";
        }
        System.out.println();
        return output;
    }

    public void printGrid() {
        String columns = "   1 2 3 4 5 6 7 8 9 10";
        char[] rows = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J'};
        System.out.println("\n" + columns);

        for (int i = 0; i < 10; i++) {
            char row = rows[i];
            String line = row + "  ";

            for (int j = 0; j < 10; j++) {
                Position pos = new Position(i, j);
                if (grid.empty(pos)) {
                    line += ". ";
                } else if (grid.miss(pos)) {
                    line += "* ";
                } else if (grid.hit(pos)) {
                    line += grid.boatInitial(pos) + " ";
                } else {
                    line += ". ";
                }
            }
            System.out.println(line);
        }
    }
}
