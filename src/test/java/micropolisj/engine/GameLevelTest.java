package micropolisj.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GameLevelTest {

    @Test
    void isValidChecksBounds() {
        assertTrue(GameLevel.isValid(GameLevel.MIN_LEVEL));
        assertTrue(GameLevel.isValid(1));
        assertTrue(GameLevel.isValid(GameLevel.MAX_LEVEL));
        assertFalse(GameLevel.isValid(GameLevel.MIN_LEVEL - 1));
        assertFalse(GameLevel.isValid(GameLevel.MAX_LEVEL + 1));
    }

    @Test
    void getStartingFundsReturnsExpectedByLevel() {
        assertEquals(20000, GameLevel.getStartingFunds(0));
        assertEquals(10000, GameLevel.getStartingFunds(1));
        assertEquals(5000, GameLevel.getStartingFunds(2));
    }

    @Test
    void getStartingFundsRejectsInvalidLevel() {
        assertThrows(Error.class, () -> GameLevel.getStartingFunds(-1));
        assertThrows(Error.class, () -> GameLevel.getStartingFunds(3));
    }
}
