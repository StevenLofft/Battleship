package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class IndexTest {

    @Test
    public void testStringInt() {
        Position pos = new Position("C", 5);
        assertEquals("C", pos.row());
        assertEquals(5, pos.col());
        assertEquals(2, pos.rowIndex());
        assertEquals(4, pos.colIndex());
    }

    @Test
    public void testIntInt() {
        Position pos = new Position(7, 3);
        assertEquals("H", pos.row());
        assertEquals(4, pos.col());
        assertEquals(7, pos.rowIndex());
        assertEquals(3, pos.colIndex());
    }

    @Test
    public void testInvalidStringInt() {
        Position pos = new Position("Z", 12);
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
        assertEquals(0, pos.rowIndex());
        assertEquals(-1, pos.colIndex());
    }

    @Test
    public void testInvalidIntInt() {
        Position pos = new Position(10, 0);
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
        assertEquals(0, pos.rowIndex());
        assertEquals(-1, pos.colIndex());
    }

    @Test
    public void testToString() {
        Position pos = new Position("D", 7);
        assertEquals("D-7", pos.toString());
    }

    @Test
    public void testDefaultConstructor() {
        Position pos = new Position("E-4");
        assertEquals("E", pos.row());
        assertEquals(4, pos.col());
        assertEquals(4, pos.rowIndex());
        assertEquals(3, pos.colIndex());
    }
}
