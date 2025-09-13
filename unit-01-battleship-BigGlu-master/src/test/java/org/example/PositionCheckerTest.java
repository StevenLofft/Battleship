package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PositionCheckerTest {

    @Test
    public void testValidPosition() {
        Position pos = PositionChecker.checkPosition("A-1");
        assertEquals("A", pos.row());
        assertEquals(1, pos.col());
    }

    @Test
    public void testRowOutOfRange() {
        Position pos = PositionChecker.checkPosition("Z-5");
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
    }

    @Test
    public void testColumnOutOfRange() {
        Position pos = PositionChecker.checkPosition("B-11");
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
    }

    @Test
    public void testNoHyphen() {
        Position pos = PositionChecker.checkPosition("B1");
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
    }

    @Test
    public void testBlankLine() {
        Position pos = PositionChecker.checkPosition("");
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
    }

    @Test
    public void testMissingRow() {
        Position pos = PositionChecker.checkPosition("-5");
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
    }

    @Test
    public void testMissingColumn() {
        Position pos = PositionChecker.checkPosition("B-");
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
    }

    @Test
    public void testColumnNotNumber() {
        Position pos = PositionChecker.checkPosition("Z-X");
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
    }

    @Test
    public void testBothOutOfRange() {
        Position pos = PositionChecker.checkPosition("Z-11");
        assertEquals("A", pos.row());
        assertEquals(-1, pos.col());
    }

    @Test
    public void testLowercaseRow() {
        Position pos = PositionChecker.checkPosition("a-1");
        assertEquals("A", pos.row());
        assertEquals(1, pos.col());
    }

    @Test
    public void testMultiDigitColumn() {
        Position pos = PositionChecker.checkPosition("A-10");
        assertEquals("A", pos.row());
        assertEquals(10, pos.col());
    }
}
