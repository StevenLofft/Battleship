package org.example;

import org.example.strategies.LofftStrategy;

public class PlayerEvaluator {

    private int maximumTurns;
    private int minimumTurns;
    private int averageTurns;

    public PlayerEvaluator(ComputerBattleshipPlayer player, int runs) {
        //player = new ComputerBattleshipPlayer(); //new instance each iteration
        player = new LofftStrategy();
        maximumTurns = -1;
        minimumTurns = 101;
        int totalTurns = 0;

        for (int i = 0; i < runs; i++) {

            BattleshipGame game = new BattleshipGame(player);

            int turns = game.play();

            // Update maximumTurns
            if (turns > maximumTurns) {
                maximumTurns = turns;
            }

            // Update minimumTurns
            if (turns < minimumTurns) {
                minimumTurns = turns;
            }

            // Add to totalTurns
            totalTurns += turns;
        }

        // Calculate averageTurns
        averageTurns = totalTurns / runs;
    }

    public int maxTurns() {
        return maximumTurns;
    }

    public int minTurns() {
        return minimumTurns;
    }

    public int averageTurns() {
        return averageTurns;
    }
}
