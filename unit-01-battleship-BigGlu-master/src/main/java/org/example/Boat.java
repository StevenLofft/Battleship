package org.example;

public class Boat {
    private String ship;
    private String direction;
    private Position startPos;
    private Boolean[] hits;

    public Boat(String vessel, Position x, String facing) {
        if (vessel.equals("Aircraft Carrier") ||
            vessel.equals("Battleship") ||
            vessel.equals("Cruiser") ||
            vessel.equals("Destroyer") ||
            vessel.equals("Submarine")) {
                ship = vessel;
        } else {
            ship = null;
        }

        if (facing.toLowerCase().equals("horizontal") || facing.toLowerCase().equals("vertical")) {
            direction = facing.toLowerCase();
        } else {
            direction = null;
        }

        if (direction != null) {
            if (direction.equals("horizontal")) {
                if (x.colIndex() + size() > 9) {
                    startPos = null;
                } else {
                    startPos = x;
                }
            } else {
                if (x.rowIndex() + size() > 9) {
                    startPos = null;
                } else {
                    startPos = x;
                }
            }
        }
        

        if (ship != null) {
            hits = new Boolean[size()];
            for (int i = 0; i < hits.length; i++) {
                hits[i] = false;
            }
        }
        
    }

    public int size() {
        if (ship.equals("Aircraft Carrier")) {return 5;}
        if (ship.equals("Battleship")) {return 4;}
        if (ship.equals("Cruiser")) {return 3;}
        if (ship.equals("Destroyer")) {return 2;}
        if (ship.equals("Submarine")) {return 3;}
        return -1;
    }

    public Boolean onBoat(Position y) {
        if (y.colIndex() == -1 || y.rowIndex() == -1) {
            return false;
        }
        for (int i = 0; i < size(); i++) {
            if (direction.equals("horizontal")) {
                if (startPos.colIndex() + i == y.colIndex() && startPos.rowIndex() == y.rowIndex()) {
                    return true;
                }
            } else {
                if (startPos.rowIndex() + i == y.rowIndex() && startPos.colIndex() == y.colIndex()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public Boolean isHit(Position y) {
        int difference = 0;

        if (!onBoat(y)) {
            return false;
        }

        if (direction.equals("horizontal")) {
            difference = y.colIndex() - startPos.colIndex();
        } else {
            difference = y.rowIndex() - startPos.rowIndex();
        }

        return hits[difference];
    }

    public void hit(Position y) {
        int difference = 0;
        if (onBoat(y)) {
            if (direction.equals("horizontal")) {
                difference = y.colIndex() - startPos.colIndex();
            } else {
                difference = y.rowIndex() - startPos.rowIndex();
            }
            hits[difference] = true;
        }
    }

    public Boolean sunk() {
        for (int i = 0; i < hits.length; i++) {
            if (!hits[i]) {
                return false;
            }
        }
        return true;
    }

    public Position position() {
        return startPos;
    }

    public String direction() {
        return direction;
    }

    public String name() {
        return ship;
    }

    public String abbreviation() {
        return ship.substring(0, 1);
    }

}
