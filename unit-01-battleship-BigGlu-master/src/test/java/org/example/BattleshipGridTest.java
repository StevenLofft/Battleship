package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BattleshipGridTest {

    @Test
    public void testConstructor() { //test that all positions are properly initialized
        BattleshipGrid grid = new BattleshipGrid();
        for (int col = 0; col < 10; col++) {
            for (int row = 0; row < 10; row++) {
                Position pos = new Position(col, row);
                assertTrue(grid.empty(pos));
                assertFalse(grid.hit(pos));
                assertFalse(grid.miss(pos));
            }
        }
    }

    @Test
    public void testShotAtHit() { //test hitting a single boat
        BattleshipGrid grid = new BattleshipGrid();
        Position pos = new Position(3, 5);
        grid.shotAt(pos, true, 'B');

        assertTrue(grid.hit(pos));
        assertFalse(grid.miss(pos));
        assertFalse(grid.empty(pos));
        assertEquals('B', grid.boatInitial(pos));
    }

    @Test
    public void testShotAtMiss() {
        BattleshipGrid grid = new BattleshipGrid();
        Position pos = new Position(6, 2);
        grid.shotAt(pos, false, 'S'); //miss at position 6,2

        assertTrue(grid.miss(pos));
        assertFalse(grid.hit(pos));
        assertFalse(grid.empty(pos));
        assertEquals('*', grid.boatInitial(pos));
    }

    @Test
    public void testEmptyMethod() {
        BattleshipGrid grid = new BattleshipGrid();
        Position pos = new Position(0, 0);
        assertTrue(grid.empty(pos));

        grid.shotAt(pos, false, 'B');
        assertFalse(grid.empty(pos));
    }

    @Test
    public void testInvalidPosition() {
        BattleshipGrid grid = new BattleshipGrid();
        Position invalidPos = new Position(-1, 0); //invalid column index
        assertFalse(grid.hit(invalidPos));
        assertFalse(grid.miss(invalidPos));
        assertFalse(grid.empty(invalidPos));
        assertEquals(']', grid.boatInitial(invalidPos));
    }

    @Test
    public void testMultipleShots() {
        BattleshipGrid grid = new BattleshipGrid();
        Position pos1 = new Position(2, 2);
        Position pos2 = new Position(4, 4);
        Position pos3 = new Position(6, 6);

        grid.shotAt(pos1, true, 'A'); //hit with boat initial 'A'
        grid.shotAt(pos2, false, 'B'); //miss
        grid.shotAt(pos3, true, 'S'); // Hit with boat initial 'S'

        //test pos1
        assertTrue(grid.hit(pos1));
        assertFalse(grid.miss(pos1));
        assertEquals('A', grid.boatInitial(pos1));

        //test pos2
        assertTrue(grid.miss(pos2));
        assertFalse(grid.hit(pos2));
        assertEquals('*', grid.boatInitial(pos2));

        //test pos3
        assertTrue(grid.hit(pos3));
        assertFalse(grid.miss(pos3));
        assertEquals('S', grid.boatInitial(pos3));
    }

    @Test
    public void testRepeatedShotsAtSamePosition() {
        BattleshipGrid grid = new BattleshipGrid();
        Position pos = new Position(7, 7);
        grid.shotAt(pos, true, 'D'); //First hit
        grid.shotAt(pos, true, 'D'); //Repeated hit

        assertTrue(grid.hit(pos));
        assertEquals('D', grid.boatInitial(pos));
    }

    @Test
    public void testBoatInitialWithoutHit() {
        BattleshipGrid grid = new BattleshipGrid();
        Position pos = new Position(5, 5);
        grid.shotAt(pos, false, 'S'); //miss at position (5,5)

        assertFalse(grid.hit(pos));
        assertTrue(grid.miss(pos));
        assertEquals('*', grid.boatInitial(pos));

        grid.shotAt(pos, true, 'C'); //now it's a hit
        assertTrue(grid.hit(pos));
        assertFalse(grid.miss(pos));
        assertEquals('C', grid.boatInitial(pos));
    }

    @Test
    public void testBoundaryPositions() {
        BattleshipGrid grid = new BattleshipGrid();
        Position pos = new Position(9, 9); //corner position
        grid.shotAt(pos, true, 'S');

        assertTrue(grid.hit(pos));
        assertEquals('S', grid.boatInitial(pos));
    }

    @Test
    public void testShotAtInvalidPosition() {
        BattleshipGrid grid = new BattleshipGrid();
        Position invalidPos = new Position(12, 12); //out of bounds
        grid.shotAt(invalidPos, true, 'B'); //should have no effect

        assertFalse(grid.hit(invalidPos));
        assertFalse(grid.miss(invalidPos));
        assertFalse(grid.empty(invalidPos));
        assertEquals(']', grid.boatInitial(invalidPos));
    }
}