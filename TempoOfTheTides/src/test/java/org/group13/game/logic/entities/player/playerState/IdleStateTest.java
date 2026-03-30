package org.group13.game.logic.entities.player.playerState;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import org.group13.game.Direction;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.testLevels.testLevel0;
import org.group13.game.testLevels.testLevel2;
import org.group13.game.testLevels.testLevel5;
import org.group13.game.testObjects.TestInputHandler;
import org.group13.game.testLevels.testLevel1;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

class IdleStateTest {
    @BeforeAll
    static void setUp() throws Exception{
        new HeadlessApplication(new ApplicationAdapter() {});
        Gdx.files = new HeadlessFiles();
        Gdx.gl = (GL20) Proxy.newProxyInstance(
                GL20.class.getClassLoader(),
                new Class[] { GL20.class },
                (proxy, method, args) -> {
                    if (method.getName().equals("glGenTexture")) return 1;
                    return null;
                }
        );
        Gdx.gl20 = Gdx.gl;
    }

    @Test
    void processValidMoveTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.RIGHT);
        Player player = new Player(new Position(2, 2), testLevel1.getInstance(), inputHandler);

        player.process(0);

        PlayerState state = player.getState();

        assert state instanceof MoveState;
    }

    @Test
    void processMoveIntoBarrierTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.RIGHT);
        Player player = new Player(new Position(2, 3), testLevel2.getInstance(), inputHandler);

        player.process(0);

        PlayerState state = player.getState();

        assert state instanceof IdleState;
    }

    @Test
    void processCaptureTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.NONE);
        Player player = new Player(new Position(4, 3), testLevel0.getInstance(), inputHandler);

        player.process(0);

        PlayerState state = player.getState();

        assert state instanceof CaptureState;
    }

    @Test
    void processTrapDamageTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.NONE);
        Player player = new Player(new Position(2, 7), testLevel5.getInstance(), inputHandler);

        player.process(0.61f);
        player.process(0);

        PlayerState state = player.getState();

        assert state instanceof DamageState;
    }

    @Test
    void processTrapNoDamageTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.NONE);
        Player player = new Player(new Position(2, 7), testLevel5.getInstance(), inputHandler);

        player.process(0.5f);
        player.process(0);

        PlayerState state = player.getState();

        assert state instanceof IdleState;
    }

    @Test
    void processTripTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.RIGHT);
        Player player = new Player(new Position(0, 0), testLevel5.getInstance(), inputHandler);

        player.process(0);

        PlayerState state = player.getState();

        assert state instanceof TripState;
    }

    @Test
    void processOtherEntityTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.NONE);
        Player player = new Player(new Position(3, 3), testLevel2.getInstance(), inputHandler);

        // Placing the player on the same tile as a barrier to test that nothing happens to the player if on a tile with an entity that isn't an enemy or reward
        // This will never happen in real game, just doing it like this to avoid modifying the test levels as much as possible
        // Essentially testing the case where the player is on a tile with a reward
        player.process(0);

        PlayerState state = player.getState();

        assert state instanceof IdleState;
    }
}