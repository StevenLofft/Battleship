package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OceanTest {
    
    @Test
    void TestAllBoatsHorizontal() {
        try { 
            Ocean ocean = new Ocean();
            ocean.placeBoat("Battleship", "horizontal", new Position(0, 0));
            ocean.placeBoat("Cruiser", "horizontal", new Position(1, 0));
            ocean.placeBoat("Destroyer", "horizontal", new Position(2, 0));
            ocean.placeBoat("Submarine", "horizontal", new Position(3, 0));
            ocean.placeBoat("Aircraft Carrier", "horizontal", new Position(4, 0));
        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(false);
        }
    }

    @Test
    void TestAllBoatsVertical() {
        try { 
            Ocean ocean = new Ocean();
            ocean.placeBoat("Battleship", "vertical", new Position(0, 0));
            ocean.placeBoat("Cruiser", "vertical", new Position(0, 1));
            ocean.placeBoat("Destroyer", "vertical", new Position(0, 2));
            ocean.placeBoat("Submarine", "vertical", new Position(0, 3));
            ocean.placeBoat("Aircraft Carrier", "vertical", new Position(0, 4));
        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(false);
        }
    }

    @Test
    void TestOverlappingBoats() {
        try { 
            Ocean ocean = new Ocean();
            ocean.placeBoat("Battleship", "vertical", new Position(0, 3));
            ocean.placeBoat("Aircraft Carrier", "horizontal", new Position(3, 0));
        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(true);
        }
    }

    @Test
    void TestOffGrid() {
        try { 
            Ocean ocean = new Ocean();
            ocean.placeBoat("Aircraft Carrier", "horizontal", new Position(5, 8));
        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(true);
        }
    }

    @Test
    void TestShootBoat() {
        try { 
            Ocean ocean = new Ocean();
            Position shoot = new Position(2, 3);
            ocean.placeBoat("Aircraft Carrier", "horizontal", shoot);
            ocean.shootAt(shoot);
            assertTrue(ocean.hit(shoot));
        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(true);
        }
    }

    @Test
    void TestMissBoat() {
        try { 
            Ocean ocean = new Ocean();
            Position myShip = new Position(2, 3);
            Position shoot = new Position(6, 7);
            ocean.placeBoat("Aircraft Carrier", "horizontal", myShip);
            ocean.shootAt(shoot);
            assertFalse(ocean.hit(shoot));
        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(true);
        }
    }

    @Test
    void TestSinkBoat() {
        try { 
            Ocean ocean = new Ocean();
            Position myShip = new Position(0, 0);
            ocean.placeBoat("Destroyer", "horizontal", myShip);
            ocean.shootAt(new Position(0, 0));
            ocean.shootAt(new Position(0, 1));
            assertTrue(ocean.sunk(new Position(0, 0)));

        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(false);
        }
    }    

    @Test
    void TestAllSunk() {
        try { 
            Ocean ocean = new Ocean();
            ocean.placeBoat("Destroyer", "horizontal", new Position(0, 0));
            ocean.shootAt(new Position(0, 0));
            ocean.shootAt(new Position(0, 1));

            ocean.placeBoat("Cruiser", "horizontal", new Position(3, 3));
            ocean.shootAt(new Position(3, 3));
            ocean.shootAt(new Position(3, 4));
            ocean.shootAt(new Position(3, 5));

            assertTrue(ocean.allSunk());

        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(false);
        }
    }

    @Test
    void TestBoatName() {
        try { 
            Ocean ocean = new Ocean();
            ocean.placeBoat("Submarine", "vertical", new Position(2, 7));

            assertEquals(ocean.boatName(new Position(2, 7)), "Submarine");

        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(false);
        }
    }

    @Test
    void TestBoatInitial() {
        try { 
            Ocean ocean = new Ocean();
            ocean.placeBoat("Submarine", "vertical", new Position(2, 7));

            assertEquals(ocean.boatInitial(new Position(2, 7)), 'S');

        } catch (Exception e) {
            System.err.println(e.getMessage());
            assertTrue(false);
        }
    }

}