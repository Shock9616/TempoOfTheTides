package org.group13.game.inputHandler;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import org.group13.game.Direction;

import java.util.ArrayList;

public class InputHandler {
    public InputHandler(){
    }

    /**
     *<p>Checks keyboard inputs and maps it to a direction </p>
     * @return Direction
     * */
    public Direction getInputDirection(){
        if (Gdx.input.isKeyJustPressed(Input.Keys.W) ||
            Gdx.input.isKeyJustPressed(Input.Keys.UP))
            return Direction.UP;

        else if (Gdx.input.isKeyJustPressed(Input.Keys.A) ||
                 Gdx.input.isKeyJustPressed(Input.Keys.LEFT))
            return Direction.LEFT;

        else if (Gdx.input.isKeyJustPressed(Input.Keys.S) ||
                 Gdx.input.isKeyJustPressed(Input.Keys.DOWN))
            return Direction.DOWN;

        else if (Gdx.input.isKeyJustPressed(Input.Keys.D) ||
                 Gdx.input.isKeyJustPressed(Input.Keys.RIGHT))
            return Direction.RIGHT;

        else return Direction.NONE;
    }
}
