package org.example;

import java.util.ArrayList;
import java.util.Random;

public class ComputerBattleshipPlayer extends BattleshipPlayer {
    private Random random = new Random();
    private ArrayList<Position> availableShots;

    public ComputerBattleshipPlayer() {
        super();
        availableShots = new ArrayList<>();
    }

    public String playerName() {
        return "Computer Player";
    }

    public String updatePlayer(Position pos, boolean hit, char initial, String boatName, boolean sunk, boolean gameOver, boolean tooManyTurns, int turns) {
        updateGrid(pos, hit, initial);
        return "";
    }

    public Position shoot() {
        int index = random.nextInt(availableShots.size());
        Position pos = availableShots.get(index);
        availableShots.remove(index);
        return pos;
    }

    public void startGame() {
        initializeGrid();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                availableShots.add(new Position(i, j));
            }
        }
    }
}
