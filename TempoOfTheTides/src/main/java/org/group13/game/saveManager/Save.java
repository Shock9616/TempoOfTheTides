package org.group13.game.saveManager;

public class Save extends SaveManager{
    private int highScore;
    private boolean level2Locked;
    private boolean level3Locked;

    public int getHighScore(){
        return highScore;
    }

    public boolean Level2isLocked(){
        return level2Locked;
    }

    public boolean Level3isLocked(){
        return level3Locked;
    }
}
