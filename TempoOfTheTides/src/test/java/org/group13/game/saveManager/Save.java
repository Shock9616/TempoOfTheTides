package org.group13.game.saveManager;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SaveTest {
    /**
     * Verifies that the default constructor initializes fields to expected values.
     */
    @Test
    void testDefaultConstructor() {
        Save save = new Save();

        Assertions.assertEquals(0, save.getHighScore(), "Default high score should be 0");
        Assertions.assertTrue(save.getLevel2(), "Level 2 should be locked by default");
        Assertions.assertTrue(save.getLevel3(), "Level 3 should be locked by default");
    }

    /**
     * Verifies that the default constructor initializes fields to expected values.
     */
    @Test
    void testSetAndGetHighScore() {
        Save save = new Save();

        save.setHighScore(100);
        Assertions.assertEquals(100, save.getHighScore(), "High score should be updated to 100");

        save.setHighScore(0);
        Assertions.assertEquals(0, save.getHighScore(), "High score should be updated to 0");
    }

    /**
     * Checks that level 2 lock status can be updated and retrieved correctly.
     */
    @Test
    void testSetAndGetLevel2Locked() {
        Save save = new Save();

        save.setLevel2Locked(false);
        Assertions.assertFalse(save.getLevel2(), "Level 2 should be unlocked");

        save.setLevel2Locked(true);
        Assertions.assertTrue(save.getLevel2(), "Level 2 should be locked again");
    }

    /**
     * Checks that level 3 lock status can be updated and retrieved correctly.
     */
    @Test
    void testSetAndGetLevel3Locked() {
        Save save = new Save();

        save.setLevel3Locked(false);
        Assertions.assertFalse(save.getLevel3(), "Level 3 should be unlocked");

        save.setLevel3Locked(true);
        Assertions.assertTrue(save.getLevel3(), "Level 3 should be locked again");
    }

    /**
     * Verifies that level 2 and level 3 lock states are independent of each other.
     */
    @Test
    void testIndependentLevelLocks() {
        Save save = new Save();

        save.setLevel2Locked(false);
        save.setLevel3Locked(true);

        Assertions.assertFalse(save.getLevel2(), "Level 2 should be unlocked");
        Assertions.assertTrue(save.getLevel3(), "Level 3 should remain locked");
    }
}