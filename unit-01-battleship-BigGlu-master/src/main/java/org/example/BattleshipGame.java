package org.example;

public class BattleshipGame {
    private Ocean ocean;
    private BattleshipPlayer player;
    private int numTurns;

    // Constructor
    public BattleshipGame(BattleshipPlayer player) {
        //System.out.println("BattleshipGame constructor started.");
        this.player = player;
        ocean = new Ocean();
        //System.out.println("Ocean created.");
        numTurns = 0;
        ocean.placeAllBoats();
        //System.out.println("All boats placed.");
        player.startGame();
        //System.out.println("Player started game.");
    }
    
    public int play() {
        while (!ocean.allSunk() && numTurns < 100) {
            numTurns++;
            Position shot = player.shoot();
            //System.out.println("Player shot at: " + shot.toString());
    
            try {
                ocean.shootAt(shot); // Execute the shot
    
                boolean hit = ocean.hit(shot);
                char boatInitial = ' ';
                String boatName = "";
                boolean sunk = false;
    
                if (hit) {
                    boatInitial = ocean.boatInitial(shot);
                    boatName = ocean.boatName(shot);
                    sunk = ocean.sunk(shot);
                }
    
                boolean gameOver = ocean.allSunk();
                boolean tooManyTurns = (numTurns > 100);
    
                System.out.print(player.updatePlayer(shot, hit, boatInitial, boatName, sunk, gameOver, tooManyTurns, numTurns));
    
                // Break the loop if the game is over
                if (gameOver || tooManyTurns) {
                    //System.out.println("Game over detected.");
                    break;
                }
    
            } catch (Exception e) {
                throw new RuntimeException("An error occurred during shooting.", e);
            }
        }
    
        // Return the number of turns it took to finish
        return numTurns;
    }
    
    

    public Ocean getOcean() {
        return ocean;
    }
}
