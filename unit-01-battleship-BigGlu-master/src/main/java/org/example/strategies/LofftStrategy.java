package org.example.strategies;

import java.util.ArrayList;

import org.example.ComputerBattleshipPlayer;
import org.example.Position;

public class LofftStrategy extends ComputerBattleshipPlayer {

    private ArrayList<Position> availableShots;
    private int[][] scoreGrid;
    private int[] remainingSizes;

    public LofftStrategy() {
        super();
        availableShots = new ArrayList<>();
        scoreGrid = new int[10][10]; //grid to hold statistical value for each position
    }

    public String name() {
        return "Steven Lofft's amazing strategy";
    }

    public String author() {
        return "Steven Lofft";
    }

    public int getShipSize(String name) {
        if (name.equals("Aircraft Carrier")) {return 5;}
        if (name.equals("Battleship")) {return 4;}
        if (name.equals("Cruiser")) {return 3;}
        if (name.equals("Destroyer")) {return 2;}
        if (name.equals("Submarine")) {return 3;}
        return -1;
    }

    public String updatePlayer(Position pos, boolean hit, char initial, String boatName, boolean sunk, boolean gameOver, boolean tooManyTurns, int turns) {
        super.updatePlayer(pos, hit, initial, boatName, sunk, gameOver, tooManyTurns, turns);
        //check if a ship was sunk
        if (sunk) {
            int shipSize = getShipSize(boatName);
            //remove the sunk ship's size from the remainingSizes array
            for (int i = 0; i < remainingSizes.length; i++) {
                if (remainingSizes[i] == shipSize) {
                    remainingSizes[i] = 0; //mark the ship size as sunk
                    break;
                }
            }
            //recalculate the score grid
            calculateScoreGrid();
        }
        return "";
    }



    public void startGame() {
        initializeGrid();
        availableShots.clear();
        remainingSizes = new int[]{2, 3, 3, 4, 5};
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                availableShots.add(new Position(row, col));
            }
        }
        calculateScoreGrid(); //initialize scores
    }


    //calculate the score for each position
    private void calculateScoreGrid() {
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                Position pos = new Position(row, col);
                if (!getGrid().empty(pos)) { //if already shot at, set score to 0
                    scoreGrid[row][col] = 0;
                } else {
                    scoreGrid[row][col] = calculateScoreForPosition(row, col);
                }
            }
        }
    }


    //calculate the score for individual position
    private int calculateScoreForPosition(int row, int col) {
        int score = 0;

        for (int shipSize : remainingSizes) {
            //check every possible orientation of the ship around the current position
            //horizontal orientations
            for (int offset = shipSize*-1; offset < shipSize; offset++) {
                if (canShipFitHorizontally(row, col - offset, shipSize)) {
                    score++;
                }
            }
            //vertical orientations
            for (int offset = shipSize*-1; offset < shipSize; offset++) {
                if (canShipFitVertically(row - offset, col, shipSize)) {
                    score++;
                }
            }
        }

        return score;
    }

    //check if a ship of a given size can fit horizontally with a starting point at (row, col)
    private boolean canShipFitHorizontally(int row, int startCol, int shipSize) {
        //check it will be in bounds
        if (startCol < 0 || startCol + shipSize > 10) {
            return false;
        }

        //check all overlapping positions are empty
        for (int i = 0; i < shipSize; i++) {
            if (!getGrid().empty(new Position(row, startCol + i))) {
                return false;
            }
        }

        return true;
    }

    //check if a ship of a given size can fit vertically with a starting point at (row, col)
    private boolean canShipFitVertically(int startRow, int col, int shipSize) {
        //check it will be in bounds
        if (startRow < 0 || startRow + shipSize > 10) {
            return false;
        }

        //check all overlapping positions are empty
        for (int i = 0; i < shipSize; i++) {
            if (!getGrid().empty(new Position(startRow + i, col))) {
                return false;
            }
        }

        return true;
    }


    private boolean isAdjacentToHit(Position pos) {
        int row = pos.rowIndex();
        int col = pos.colIndex();

        Boolean up = false;
        Boolean down = false;
        Boolean left = false;
        Boolean right = false;
        //check grid for hits in adjacent positions
        if (row - 1 >= 0) {
            up = getGrid().hit(new Position(row - 1, col));
        }
        if (row + 1 <= 9) {
            down = getGrid().hit(new Position(row + 1, col));
        }
        if (col - 1 >= 0) {
            left = getGrid().hit(new Position(row, col - 1));
        }
        if (col + 1 <= 9) {
            right = getGrid().hit(new Position(row, col + 1));
        }
        return up||down||left||right;
    }

    public Position shoot() {
        Position bestShot = null;
        int maxScore = -1;

        for (Position pos : availableShots) {
            int row = pos.rowIndex();
            int col = pos.colIndex();

            if (col < 0) {
                col *= -1;
            }
            if (row < 0) {
                row *= -1;
            }

            int score = scoreGrid[row][col];

            if (isAdjacentToHit(new Position(row, col))) {
                score *= 10; //heavily favor positions adjacent to hits
            }

            if (score > maxScore) {
                maxScore = score;
                bestShot = pos;
            }
        }

        if (bestShot != null) {
            availableShots.remove(bestShot);
            return bestShot;
        } else {
            Position fallback = availableShots.get(0);
            availableShots.remove(0);
            return fallback;
        }
    }
}
