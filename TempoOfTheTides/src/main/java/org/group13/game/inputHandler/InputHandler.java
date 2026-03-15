package org.group13.game.inputHandler;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import org.group13.game.Direction;

import java.util.ArrayList;

public class InputHandler {
    float moveCooldown = 0.15f; // seconds between moves
    float moveTimer = 0f;

    public InputHandler(){

    }

    /**
     *<p>Checks keyboard inputs and maps it to a direction </p>
     * @return Direction
     * */
    public Direction getInputDirection(){
        float delta = Gdx.graphics.getDeltaTime();

        moveTimer -= delta;

        if (moveTimer <= 0) {
            if (Gdx.input.isKeyPressed(Input.Keys.W) ||
                    Gdx.input.isKeyPressed(Input.Keys.UP)) {
                moveTimer = moveCooldown;
                return Direction.UP;
            }
            else if (Gdx.input.isKeyPressed(Input.Keys.S) ||
                    Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
                moveTimer = moveCooldown;
                return Direction.DOWN;
            }
            else if (Gdx.input.isKeyPressed(Input.Keys.A) ||
                    Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
                moveTimer = moveCooldown;
                return Direction.LEFT;
            }
            else if (Gdx.input.isKeyPressed(Input.Keys.D) ||
                    Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
                moveTimer = moveCooldown;
                return Direction.RIGHT;
            }

            else return Direction.NONE;
        }
        return Direction.NONE;
    }
}
