package org.example;

public class BattleshipGrid {
    private char[][] Grid;
    private String initialList = "ABCDS";

    public BattleshipGrid() {
        Grid = new char[10][10];
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                Grid[row][col] = '.';
            }
        }
    }


    public void shotAt(Position pos, boolean hit, char initial) {
        if (pos.col() == -1) {
            return;
        }
        if (initialList.indexOf(initial) < 0) {
            Grid[pos.rowIndex()][pos.colIndex()] = '*';
        }
        if (hit) {
            Grid[pos.rowIndex()][pos.colIndex()] = initial;
        } else {
            Grid[pos.rowIndex()][pos.colIndex()] = '*';
        }
    }

    public boolean hit(Position pos) {
        if (pos.col() == -1) {
            return false;
        }
        char cell = Grid[pos.rowIndex()][pos.colIndex()];
        return cell != '.' && cell != '*';
    }

    public boolean miss(Position pos) {
        if (pos.col() == -1) {
            return false;
        }
        return Grid[pos.rowIndex()][pos.colIndex()] == '*';
    }

    public boolean empty(Position pos) {
        if (pos.col() == -1) {
            return false;
        }
        return Grid[pos.rowIndex()][pos.colIndex()] == '.';
    }

    public char boatInitial(Position pos) {
        if (pos.col() == -1) {
            return ']';
        }
        return Grid[pos.rowIndex()][pos.colIndex()];
    }

    
}
