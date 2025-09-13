package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoatTest {

    @Test
    public void testConstructorValid() {
        Position start = new Position(2, 3);
        Boat boat = new Boat("Battleship", start, "horizontal");

        assertEquals("Battleship", boat.name());
        assertEquals(4, boat.size());
        assertEquals(start, boat.position());
        assertEquals("horizontal", boat.direction());
        assertEquals("B", boat.abbreviation());
    }

    @Test
    public void testConstructorInvalid() {
        Position start = new Position(2, 3);
        Boat boat = new Boat("Steven", start, "down");

        assertEquals(boat.name(), null);
        assertEquals(boat.direction(), null);
    }

    @Test
    public void testSizeAircraft() {
        Position start = new Position(0, 0);
        Boat boat = new Boat("Aircraft Carrier", start, "horizontal");

        assertEquals(5, boat.size());
    }

    @Test
    public void testOnBoatHorizontal() {
        Position start = new Position(2, 3);
        Boat boat = new Boat("Battleship", start, "horizontal");

        Position hitPos = new Position(2, 5);
        assertTrue(boat.onBoat(hitPos));

        Position missPos = new Position(3, 5);
        assertFalse(boat.onBoat(missPos));
    }

    @Test
    public void testOnBoatVertical() {
        Position start = new Position(2, 3);
        Boat boat = new Boat("Battleship", start, "vertical");

        Position hitPos = new Position(4, 3);
        assertTrue(boat.onBoat(hitPos));

        Position missPos = new Position(4, 4);
        assertFalse(boat.onBoat(missPos));
    }

    @Test
    public void testValidHit() {
        Position start = new Position(0, 0);
        Boat boat = new Boat("Destroyer", start, "horizontal");

        Position hitPos = new Position(0, 1);
        boat.hit(hitPos);

        assertTrue(boat.isHit(hitPos));
    }

    @Test
    public void testInvalidHit() {
        Position start = new Position(0, 0);
        Boat boat = new Boat("Destroyer", start, "horizontal");

        Position missPos = new Position(1, 1);
        boat.hit(missPos);

        assertFalse(boat.isHit(missPos));
    }

    @Test
    public void testSunk() {
        Position start = new Position(0, 0);
        Boat boat = new Boat("Destroyer", start, "horizontal");

        boat.hit(new Position(0, 0));
        boat.hit(new Position(0, 1));

        assertTrue(boat.sunk());
    }

    @Test
    public void testNotSunk() {
        Position start = new Position(0, 0);
        Boat boat = new Boat("Destroyer", start, "horizontal");

        boat.hit(new Position(0, 0));

        assertFalse(boat.sunk());
    }

    @Test
    public void testAbbreviation() {
        Position start = new Position(0, 0);
        Boat boat = new Boat("Aircraft Carrier", start, "horizontal");

        assertEquals("A", boat.abbreviation());
    }

    @Test
    public void testDirection() {
        Position start = new Position(0, 0);
        Boat boat = new Boat("Submarine", start, "vertical");

        assertEquals("vertical", boat.direction());
    }

    @Test
    public void testPosition() {
        Position start = new Position(2, 3);
        Boat boat = new Boat("Cruiser", start, "horizontal");

        assertEquals(start, boat.position());
    }
    
    @Test
    public void testShipOOBHorizontal() {
        Position start = new Position(2, 8);
        Boat boat = new Boat("Aircraft Carrier", start, "horizontal");

        assertNull(boat.position());
    }

    @Test
    public void testShipSizeOOBVertical() {
        Position start = new Position(8, 2);
        Boat boat = new Boat("Aircraft Carrier", start, "vertical");

        assertNull(boat.position());
    }
}
