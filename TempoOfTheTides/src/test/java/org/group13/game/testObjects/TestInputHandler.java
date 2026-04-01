package org.group13.game.testObjects;

import org.group13.game.Direction;
import org.group13.game.inputHandler.InputHandler;

public class TestInputHandler extends InputHandler {
    Direction direction;
    public TestInputHandler(Direction direction) {
        this.direction = direction;
    }

    public Direction getInputDirection() {
        return this.direction;
    }
}
