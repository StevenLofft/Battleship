package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PositionTest {

    @Test
    public void testLowerEdge() {
        Position Position1 = new Position("A", 1);
        assertEquals("A", Position1.row());
        assertEquals(1, Position1.col());
    }

    @Test
    public void testUpperEdge() {
        Position Position2 = new Position("J", 10);
        assertEquals("J", Position2.row());
        assertEquals(10, Position2.col());
    }

    @Test
    public void testLowercaseLowEdge() {
        Position Position3 = new Position("a", 10);
        assertEquals("A", Position3.row());
        assertEquals(10, Position3.col());
    }

    @Test
    public void testLowercaseUpperEdge() {
        Position Position4 = new Position("j", 1);
        assertEquals("J", Position4.row());
        assertEquals(1, Position4.col());
    }

    @Test
    public void testInvalidRow() {
        Position Position6 = new Position("Z", 5);
        assertEquals("A", Position6.row());
        assertEquals(-1, Position6.col());
    }

    @Test
    public void testInvalidColumn() {
        Position Position7 = new Position("f", 13);
        assertEquals("A", Position7.row());
        assertEquals(-1, Position7.col());
    }

    @Test
    public void testBothInvalid() {
        Position Position8 = new Position("x", 35);
        assertEquals("A", Position8.row());
        assertEquals(-1, Position8.col());
    }

    @Test
    public void testInvalidToStringBoth() {
        Position Position9 = new Position("P", -4);
        assertEquals("A--1", Position9.toString());
    }

    @Test
    public void testInvalidToStringCol() {
        Position Position10 = new Position("D", -4);
        assertEquals("A--1", Position10.toString());
    }

    @Test
    public void testInvalidToStringRow() {
        Position Position11 = new Position("m", 3);
        assertEquals("A--1", Position11.toString());
    }

    @Test
    public void testToString() {
        Position Position12 = new Position("a", 10);
        assertEquals("A-10", Position12.toString());
    }
}
