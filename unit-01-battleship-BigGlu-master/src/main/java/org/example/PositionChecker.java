package org.example;

public class PositionChecker {

    public static Position checkPosition(String inputPos) {
        inputPos = inputPos.toUpperCase();
        String alphabet = "ABCDEFGHIJ";

        //check format is "(row)-(column)"
        if (!inputPos.matches("[A-Z]-d{1,2}") && !inputPos.matches("[A-Z]-.*")) {
            return new Position("A", -1);
        }

        String[] pos = inputPos.split("-");
        String row = pos[0];
        int col;

        //check for col
        if (pos.length < 2 || pos[1].isEmpty()) {
            return new Position("A", -1);
        }

        //check col is number
        try {
            col = Integer.parseInt(pos[1]);
        } catch (NumberFormatException e) {
            return new Position("A", -1);
        }

        //check row & col are in range
        if (alphabet.indexOf(row) < 0 || col < 1 || col > 10) {
            return new Position("A", -1);
        }

        return new Position(row, col);
    }
}
