package org.group13.game.saveManager;

import java.io.*;
import java.nio.file.Files;
/**
 * Handles reading and writing Save objects to a CSV file.
 * CSV format: highScore,level2Locked,level3Locked
 * Example: 450,true,false
 */
public class SaveManager {
    File saveFile;
    Save save;


    public SaveManager(){
        save = new Save();
        saveFile = new File("saves/save.csv");
    }

    public Save readSave(Save save){
        if (!saveFile.exists()){
            return save;
        }

        try {
            String line = Files.readString(saveFile.toPath());
            String[] values = line.split(",");

            save.highScore = Integer.parseInt(values[0]);
            save.level2Locked = Boolean.parseBoolean(values[1]);
            save.level3Locked = Boolean.parseBoolean(values[2]);

            return save;

        } catch (IOException e) {
            e.printStackTrace();
            return save;
        }
    }

    public Save writeSave(Save save){
        try (FileWriter writer = new FileWriter(saveFile)) {

            writer.write(
                    save.highScore + "," +
                    save.level2Locked + "," +
                    save.level3Locked);

            return save;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
