package org.group13.game.inputHandler;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import org.group13.game.Direction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InputHandlerTest {

    private InputHandler inputHandler;
    private Input mockInput;

    /**
     * Set up new instance of InputHandler before each test
     * using Mockito to mock inputs
     * */
    @BeforeEach
    void setUp() {
        inputHandler = new InputHandler();

        // mock LibGDX input
        mockInput = mock(Input.class);
        Gdx.input = mockInput;
    }

    /**
     * Test if W and up arrow keys are properly mapped to UP direction
     * */
    @Test
    void returnsUp_whenUpOrWPressed() {
        when(mockInput.isKeyPressed(Input.Keys.W)).thenReturn(true);
        Direction result = inputHandler.getInputDirection();
        assertEquals(Direction.UP, result);

        when(mockInput.isKeyPressed(Input.Keys.UP)).thenReturn(true);
        result = inputHandler.getInputDirection();
        assertEquals(Direction.UP, result);
    }

    /**
     * Test if S and down arrow keys are properly mapped to DOWN direction
     * */
    @Test
    void returnsDown_whenDownOrSPressed() {
        when(mockInput.isKeyPressed(Input.Keys.S)).thenReturn(true);
        Direction result = inputHandler.getInputDirection();
        assertEquals(Direction.DOWN, result);

        when(mockInput.isKeyPressed(Input.Keys.DOWN)).thenReturn(true);
        result = inputHandler.getInputDirection();
        assertEquals(Direction.DOWN, result);
    }

    /**
     * Test if A and left arrow keys are properly mapped to LEFT direction
     * */
    @Test
    void returnsLeft_whenLeftOrAPressed() {
        when(mockInput.isKeyPressed(Input.Keys.A)).thenReturn(true);
        Direction result = inputHandler.getInputDirection();
        assertEquals(Direction.LEFT, result);

        when(mockInput.isKeyPressed(Input.Keys.LEFT)).thenReturn(true);
        result = inputHandler.getInputDirection();
        assertEquals(Direction.LEFT, result);
    }

    /**
     * Test if D and right arrow keys are properly mapped to RIGHT direction
     * */
    @Test
    void returnsRight_whenRightOrDPressed() {
        when(mockInput.isKeyPressed(Input.Keys.D)).thenReturn(true);
        Direction result = inputHandler.getInputDirection();
        assertEquals(Direction.RIGHT, result);

        when(mockInput.isKeyPressed(Input.Keys.RIGHT)).thenReturn(true);
        result = inputHandler.getInputDirection();
        assertEquals(Direction.RIGHT, result);
    }

    /**
     * Test if returns NONE direction when no keys are pressed
     * */
    @Test
    void returnsNone_whenNoKeyPressed() {
        Direction result = inputHandler.getInputDirection();
        assertEquals(Direction.NONE, result);
    }

    /**
     * Test if lock properly disallows second input while first input still held
     * */
    @Test
    void keyIsLocked_whenHeldDown() {
        when(mockInput.isKeyPressed(Input.Keys.W)).thenReturn(true);

        // first press: should register
        Direction first = inputHandler.getInputDirection();

        // second input should NOT register
        Direction second = inputHandler.getInputDirection();

        assertEquals(Direction.UP, first);
        assertEquals(Direction.NONE, second);
    }
}