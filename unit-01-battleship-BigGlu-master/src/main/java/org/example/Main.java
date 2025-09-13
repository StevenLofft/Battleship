package org.example;

import java.util.Scanner;

import org.example.strategies.LofftStrategy;

public class Main {
    public static void main(String[] args) {
        BattleshipSimulation();
        //BattleshipFX.main(args);
    }


    public static void BattleshipSimulation() {
        Scanner input = new Scanner(System.in);

        System.out.print("\nWelcome to my Battleship Game!\n" + "Enter 1 to run a Simulation\n" + "Enter 2 to Play for Yourself\n" + "Your Choice: ");
        int choice = input.nextInt();

        if (choice == 1) {
            LofftStrategy player = new LofftStrategy();
            //ComputerBattleshipPlayer player = new ComputerBattleshipPlayer();
            //Uncomment in PlayerEvaluator too1
            int runs = 100;

            PlayerEvaluator evaluator = new PlayerEvaluator(player, runs);

            System.out.println("\n\nPlayer Evaluation over " + runs + " runs:");
            System.out.println("Maximum turns taken: " + evaluator.maxTurns());
            System.out.println("Minimum turns taken: " + evaluator.minTurns());
            System.out.println("Average turns taken: " + evaluator.averageTurns());
        } else {
            BattleshipPlayer player = new BattleshipPlayer();

            BattleshipGame game = new BattleshipGame(player);

            int turnsTaken = game.play();

            if (game.getOcean().allSunk()) {
                System.out.println("Congratulations! You sank all the ships in " + turnsTaken + " turns.");
            } else {
                System.out.println("Game over! You reached the maximum number of 100 turns.");
            }
        }
    }
}
