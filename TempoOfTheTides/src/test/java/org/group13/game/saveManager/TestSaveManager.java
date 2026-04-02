package org.group13.game.saveManager;

import java.io.File;

public class TestSaveManager extends SaveManager {
    public TestSaveManager() {
        super();
        this.saveFile = new File("src/test/saves/save.csv");
    }
}
