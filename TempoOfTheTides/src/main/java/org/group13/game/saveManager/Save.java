package org.group13.game.saveManager;
/**
 * Represents the player's save data for the game.
 * Contains the high score and the locked/unlocked status of levels.
 */
public class Save {
    /// The player's high score
    protected int highScore;
    ///  Whether level 2 is locked
    protected boolean level2Locked;

    ///  Whether level 3 is locked
    protected boolean level3Locked;

    /**
     * Default constructor. Initializes a default save.
     * By default, high score is 0 and levels 2 and 3 are locked.
     */
    public Save() {
        this.highScore = 0;
        this.level2Locked = true;
        this.level3Locked = true;
    }

    /**
     * Gets the player's high score.
     * @return the high score
     */
    public int getHighScore(){
        return highScore;
    }
    /**
     * Checks if level 2 is locked.
     * @return true if level 2 is locked, false otherwise
     */
    public boolean getLevel2(){
        return level2Locked;
    }
    /**
     * Checks if level 3 is locked.
     * @return true if level 3 is locked, false otherwise
     */
    public boolean getLevel3(){
        return level3Locked;
    }
    /**
     * Sets the player's high score.
     * @param highScore the high score to set
     */
    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }
    /**
     * Sets the locked/unlocked status of level 2.
     * @param level2Locked true to lock level 2, false to unlock
     */
    public void setLevel2Locked(boolean level2Locked) {
        this.level2Locked = level2Locked;
    }
    /**
     * Sets the locked/unlocked status of level 3.
     * @param level3Locked true to lock level 3, false to unlock
     */
    public void setLevel3Locked(boolean level3Locked) {
        this.level3Locked = level3Locked;
    }
}
