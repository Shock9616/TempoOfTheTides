package org.group13.game.saveManager;

import org.junit.jupiter.api.*;
import java.io.File;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the SaveManager class to ensure correct reading and writing of save data.
 */
class SaveManagerTest {

    private SaveManager manager;
    private File testFile;

    /**
     * Sets up a fresh SaveManager and test file before each test.
     */
    @BeforeEach
    void setUp() {
        manager = new TestSaveManager();
        testFile = new File("src/test/saves/save.csv");
        testFile.getParentFile().mkdirs();
        testFile.delete(); // ensure clean state
    }

    /**
     * Verifies that a new save file is created with default values if none exists.
     */
    @Test
    void testReadSaveFileNotExists() {
        Save save = manager.readSave();

        assertEquals(0, save.getHighScore());
        assertTrue(save.getLevel2());
        assertTrue(save.getLevel3());
        assertTrue(testFile.exists());
    }

    /**
     * Ensures that writing a save correctly persists values to the file.
     */
    @Test
    void testWriteSave() {
        Save save = new Save();
        save.setHighScore(500);
        save.setLevel2Locked(false);
        save.setLevel3Locked(false);

        Save result = manager.writeSave(save);

        assertNotNull(result);
        assertTrue(testFile.exists());
    }

    /**
     * Checks that reading a previously written save returns correct values.
     */
    @Test
    void testReadAfterWrite() {
        Save save = new Save();
        save.setHighScore(300);
        save.setLevel2Locked(false);
        save.setLevel3Locked(true);

        manager.writeSave(save);
        Save loaded = manager.readSave();

        assertEquals(300, loaded.getHighScore());
        assertFalse(loaded.getLevel2());
        assertTrue(loaded.getLevel3());
    }

    /**
     * Ensures writeSave returns null if an I/O error occurs.
     */
    @Test
    void testWriteSaveIOException() {
        SaveManager badManager = new SaveManager();
        badManager.saveFile = new File("/invalid/path/save.csv");

        Save result = badManager.writeSave(new Save());

        assertNull(result);
    }
}