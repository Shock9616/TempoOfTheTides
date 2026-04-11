package org.group13.game.inputHandler;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import org.group13.game.Direction;

/**
 * InputHandler handles all inputs sent via keyboard and returns it as a {@link Direction} enum
 * */
public class InputHandler {
    boolean[] keyLocked = new boolean[256];

    /**
     * Create new InputHandler
     */
    public InputHandler(){
    }

    /**
     * Checks the current keyboard input and converts it into a movement direction.
     * The input is only captured once per press (lock until release)
     * @return Direction
     * */
    public Direction getInputDirection(){
        if (keyPressed(Input.Keys.W) || keyPressed(Input.Keys.UP)) {
            return Direction.UP;
        }
        if (keyPressed(Input.Keys.S) || keyPressed(Input.Keys.DOWN)) {
            return Direction.DOWN;
        }
        if (keyPressed(Input.Keys.A) || keyPressed(Input.Keys.LEFT)) {
            return Direction.LEFT;
        }
        if (keyPressed(Input.Keys.D) || keyPressed(Input.Keys.RIGHT)) {
            return Direction.RIGHT;
        }
        return Direction.NONE;
    }

    /**
     * Helper method that checks if a key has been pressed while preventing repeated presses
     * while the key is held down
     * */
    private boolean keyPressed(int key){
        if(Gdx.input.isKeyPressed(key)){
            if(!keyLocked[key]){
                keyLocked[key] = true;
                return true;
            }
        } else{
            keyLocked[key] = false;
        }
        return false;
    }
}
