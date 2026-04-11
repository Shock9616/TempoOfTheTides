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

    /**
     * Constructs a new SaveManager with a default {@link Save}
     * and a path {@link File}
     * */
    public SaveManager(){
        save = new Save();
        saveFile = new File("TempoOfTheTides/saves/save.csv");
    }

    /**
     * reads save.csv file and returns results as {@link Save} object
     * if unable to open, creates a new save.csv with default attributes
     *
     * @return the {@link Save} read from the save file
     * */
    public Save readSave(){
        if (!saveFile.exists()){
            System.out.println("saveFile not found: "
                    + this.save.getHighScore() + ", "
                    + this.save.getLevel2() + ", "
                    + this.save.getLevel3());
            writeSave(this.save);
            return this.save;
        }

        try {
            String line = Files.readString(saveFile.toPath());
            String[] values = line.split(",");

            this.save.highScore = Integer.parseInt(values[0]);
            this.save.level2Locked = Boolean.parseBoolean(values[1]);
            this.save.level3Locked = Boolean.parseBoolean(values[2]);
            return this.save;

        } catch (IOException e) {
            return save;
        }
    }

    /**
     * reads a {@link Save} object and writes to a save.csv file
     *
     * @param save the {@link Save} to write to the save file
     * @return the {@link Save} that was written
     * */
    public Save writeSave(Save save){
        try (FileWriter writer = new FileWriter(saveFile)) {
            writer.write(
                    save.highScore + "," +
                    save.level2Locked + "," +
                    save.level3Locked);

            return save;
        } catch (IOException e) {
            return null;
        }
    }
}
