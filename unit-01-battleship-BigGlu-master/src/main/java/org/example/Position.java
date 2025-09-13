package org.example;

import java.util.Scanner;

public class Position {
    private String row;
    private int col;
    private int indexRow;
    String alphabet = "ABCDEFGHIJ";
    String[] arrAlphabet = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};

    // Constructor with row and column as parameters
    public Position(String r, int c) {
        r = r.toUpperCase();
        if (c > 0 && c < 11) {
            col = c;
        } else {
            row = "A";
            col = -1;
        }
        if (alphabet.indexOf(r) >= 0 && col != -1) {
            row = r;
        } else {
            row = "A";
            col = -1;
        }
        indexRow = rowIndex();
    }

    // Constructor with integer row and column
    public Position(int r, int c) {
        if (r >= 0 && r < arrAlphabet.length) {
            row = arrAlphabet[r];
        } else {
            row = "A";
            col = -1;
        }
        if (c >= 0 && c < 10 && col != -1) {
            col = c+1;
        } else {
            row = "A";
            col = -1;
        }
        indexRow = rowIndex();
    }

    // Default constructor
    public Position() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Position: ");
        String str = input.next().trim();
        Position pos = PositionChecker.checkPosition(str);
        this.row = pos.row;
        this.col = pos.col;
        indexRow = rowIndex();
    }

    //simulate console entry for tests
    public Position(String str) {
        Position pos = PositionChecker.checkPosition(str);
        this.row = pos.row;
        this.col = pos.col;
        indexRow = rowIndex();
    }                                                  

    // Getter for row
    public String row() {
        return row;
    }

    // Getter for column
    public int col() {
        return col;
    }

    public String toString() {
        String output = "";
        if (alphabet.indexOf(row) >= 0) {
            output += row;
        } else {
            output += "A";
            col = -1;
        }
        output += "-";
        if (col > 0 && col < 11) {
            output += col;
        } else {
            output = "A--1";
        }

        return output;
    }

    // Get the row index
    public int rowIndex() {
        indexRow = alphabet.indexOf(row);
        return indexRow;
    }

    // Get the column index
    public int colIndex() {
        if (col >= 1 && col <= 10) {
            return col - 1;
        } else {
            return -1;
        }
    }
    
}
