package org.junit.jupiter;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GameTest {

    @Test
    public void testAddPlayers() {
        Game g = new Game();
        assertTrue(g.addPlayer("Alice"));
        assertTrue(g.addPlayer("Bob"));
        assertTrue(g.addPlayer("Charlie"));
        assertFalse(g.addPlayer("David")); // Cannot add more than 3
    }

    @Test
    public void testDuplicateNames() {
        Game g = new Game();
        assertTrue(g.addPlayer("Alice"));
        assertFalse(g.addPlayer("Alice")); // Duplicate should fail
    }

    @Test
    public void testMinimumPlayersRequired() {
        Game g = new Game();
        g.addPlayer("Alice");
        g.addPlayer("Bob");
        assertEquals(2, g.getPlayers().size()); // Only 2 players added
    }
}
