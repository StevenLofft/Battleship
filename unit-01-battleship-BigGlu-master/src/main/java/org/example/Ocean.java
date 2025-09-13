package org.example;

import java.util.Random;

public class Ocean {
    private Boat[] boats;
    private String[] availableBoats;
    private int boatCount;

    public Ocean() {
        //System.out.println("Ocean constructor started.");
        boats = new Boat[5];
        availableBoats = new String[] {"Submarine", "Destroyer", "Cruiser", "Battleship", "Aircraft Carrier"};
        boatCount = 0;
        //System.out.println("Ocean initialized.");
    }
    

    public void placeBoat(String boatName, String direction, Position pos) throws Exception {
        Boat ship = new Boat(boatName, pos, direction);
        if (ship.name() == null) {
            throw new Exception("Invalid Boat Name"); // Check valid name
        }
    
        if (ship.direction() == null) {
            throw new Exception("Invalid Facing Direction"); // Check valid direction
        }
    
        if (ship.position() == null) {
            throw new Exception("Ship Out of Bounds"); // Check valid start position
        }
    
        // Check if the boat is available to be placed
        boolean available = false;
        for (int i = 0; i < availableBoats.length; i++) {
            if (availableBoats[i] != null && availableBoats[i].equals(boatName)) {
                // Boat is available
                available = true;
                break;
            }
        }
    
        if (!available) {
            throw new Exception("Ship already placed");
        }
    
        // Check if the ship is within bounds (adjusted for zero-based indexing)
        if (direction.equals("horizontal")) {
            if (pos.colIndex() + ship.size() - 1 >= 10) {
                throw new Exception("Ship Out of Bounds");
            }
        } else {
            if (pos.rowIndex() + ship.size() - 1 >= 10) {
                throw new Exception("Ship Out of Bounds");
            }
        }
    
        // Check if the position overlaps with existing boats
        for (int i = 0; i < boatCount; i++) {
            for (int j = 0; j < ship.size(); j++) {
                int checkRow = pos.rowIndex();
                int checkCol = pos.colIndex();
                if (direction.equals("horizontal")) {
                    checkCol += j;
                } else {
                    checkRow += j;
                }
                if (checkRow < 0 || checkRow >= 10 || checkCol < 0 || checkCol >= 10) {
                    continue; // Skip out-of-bounds positions
                }
                Position checkPos = new Position(checkRow, checkCol);
                if (boats[i].onBoat(checkPos)) {
                    throw new Exception("Position overlaps with another boat");
                }
            }
        }
    
        // Place the boat
        boats[boatCount] = ship;
        boatCount++;
    
        // Now remove the boat from availableBoats
        for (int i = 0; i < availableBoats.length; i++) {
            if (availableBoats[i] != null && availableBoats[i].equals(boatName)) {
                availableBoats[i] = null;
                break;
            }
        }
    }
    

    public void shootAt(Position pos) throws Exception {
        if (pos.rowIndex() > 9 || pos.colIndex() > 9) {
            throw new Exception("Position Out of Bounds");
        }
        for (int i = 0; i < boatCount; i++) {
            if (boats[i].onBoat(pos)) {
                boats[i].hit(pos);
                return;
            }
        }
    }

    public boolean hit(Position pos) throws Exception {
        if (pos.rowIndex() > 9 || pos.colIndex() > 9) {
            throw new Exception("Position Out of Bounds");
        }
        for (int i = 0; i < boatCount; i++) {
            if (boats[i].onBoat(pos)) {
                return boats[i].isHit(pos);
            }
        }
        return false;
    }

    public String boatName(Position pos) throws Exception {
        if (pos.rowIndex() > 9 || pos.colIndex() > 9 || pos.rowIndex() < 0 || pos.colIndex() < 0) {
            throw new Exception("Position Out of Bounds");
        }
        for (int i = 0; i < boatCount; i++) {
            if (boats[i].onBoat(pos)) {
                return boats[i].name();
            }
        }
        return null;
    }
    

    public char boatInitial(Position pos) throws Exception {
        String name = boatName(pos);
        if (name != null && !name.isEmpty()) {
            return name.charAt(0);
        } else {
            return ' ';
        }
    }
    

    public boolean sunk(Position pos) throws Exception {
        if (pos.rowIndex() > 9 || pos.colIndex() > 9) {
            throw new Exception("Position Out of Bounds");
        }
        for (int i = 0; i < boatCount; i++) {
            if (boats[i].onBoat(pos) && boats[i].sunk()) {
                return true;
            }
        }
        return false;
    }

    public boolean allSunk() {
        for (int i = 0; i < boatCount; i++) {
            if (!boats[i].sunk()) {
                return false;
            }
        }
        return true;
    }

    public void placeAllBoats() {
        //System.out.println("Starting random boat placement...");
        Random random = new Random();
        for (String boat : availableBoats) {
            if (boat == null) {
                continue; // Skip null entries
            }
            boolean placed = false;
            int attempts = 0;
            int maxAttempts = 1000; // Prevent infinite loops
            while (!placed && attempts < maxAttempts) {
                attempts++;
                int row = random.nextInt(10); // Generate random row index (0-9)
                int col = random.nextInt(10); // Generate random column index (0-9)
                String direction = random.nextBoolean() ? "horizontal" : "vertical"; // Randomly choose direction
                Position pos = new Position(row, col);
                try {
                    // Attempt to place the boat
                    placeBoat(boat, direction, pos);
                    placed = true;
                    //System.out.println(boat + " placed at " + pos.toString() + " facing " + direction + ".");
                } catch (Exception e) {
                    // System.out.println("Failed to place " + boat + " at " + pos.toString() + " facing " + direction + ": " + e.getMessage());
                }
            }
            if (!placed) {
                throw new RuntimeException("Failed to place " + boat + " after " + attempts + " attempts.");
            }
        }
        //System.out.println("All boats placed successfully.");
    }
    
    
    
}
