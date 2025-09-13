package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;

public class BattleshipPlayerTest {
    @Test
    public void testBPConstructor() {
        BattleshipPlayer player = new BattleshipPlayer();
        assertNull(player.playerName());
    }

    @Test
    public void testStartGame() {
        String simulatedInput = "Alice"; //simulate inputting 'Alice'
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes())); 
        BattleshipPlayer player = new BattleshipPlayer();
        player.startGame();
        assertNotNull(player.getGrid()); //grid exists
        assertEquals("Alice", player.playerName()); //name Alice
    }

    @Test
    public void testShootValidInput() {
        String simulatedInput = "A-5"; //simulate inputting 'A-5'
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
        BattleshipPlayer player = new BattleshipPlayer();
        player.initializeGrid();
        Position pos = player.shoot();
        assertEquals("A", pos.row());
        assertEquals(5, pos.col());
    }
    
    @Test
    public void testUpdateGrid() {
        BattleshipPlayer player = new BattleshipPlayer();
        player.initializeGrid();
        Position pos = new Position("A", 1);
        player.updateGrid(pos, true, 'C');
        BattleshipGrid grid = player.getGrid();
        assertEquals('C', grid.boatInitial(new Position(0,0)));
    }
    
    @Test
    public void testGetGrid() {
        BattleshipPlayer player = new BattleshipPlayer();
        player.initializeGrid();
        assertNotNull(player.getGrid());
    }
    
    @Test
    public void testInitializeGrid() {
        BattleshipPlayer player = new BattleshipPlayer();
        player.initializeGrid();
        player.initializeGrid();
        BattleshipGrid grid = player.getGrid();
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                assertEquals('.', grid.boatInitial(new Position(row,col)));
            }
        }
    }
    
}
