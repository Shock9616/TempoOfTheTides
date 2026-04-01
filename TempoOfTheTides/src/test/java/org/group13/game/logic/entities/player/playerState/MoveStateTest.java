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
import org.group13.game.logic.tiles.Tile;
import org.group13.game.testLevels.testLevel1;
import org.group13.game.testLevels.testLevel5;
import org.group13.game.testObjects.TestInputHandler;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

class MoveStateTest {
    @BeforeAll
    static void setUp() throws Exception {
        new HeadlessApplication(new ApplicationAdapter() {
        });
        Gdx.files = new HeadlessFiles();
        Gdx.gl = (GL20) Proxy.newProxyInstance(
                GL20.class.getClassLoader(),
                new Class[]{GL20.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("glGenTexture")) return 1;
                    return null;
                }
        );
        Gdx.gl20 = Gdx.gl;
    }

    @Test
    void successfulMoveTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.NONE);
        Player player = new Player(new Position(2, 2), testLevel1.getInstance(), inputHandler);

        Tile previous = player.currentTile();
        Tile target = player.tileInDirection(Direction.RIGHT);

        player.changeState(new MoveState(target, previous));
        player.process(0.3f);

        PlayerState state = player.getState();

        assert state instanceof IdleState;
    }

    @Test
    void alreadyMovedTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.NONE);
        Player player = new Player(new Position(2, 2), testLevel1.getInstance(), inputHandler);

        Tile previous = player.currentTile();
        Tile target = player.tileInDirection(Direction.RIGHT);

        player.changeState(new MoveState(target, previous));
        player.process(0.1f);
        player.process(0f);

        PlayerState state = player.getState();

        assert state instanceof MoveState;
    }

    @Test
    void moveOntoTrapTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.NONE);
        Player player = new Player(new Position(2, 6), testLevel5.getInstance(), inputHandler);

        Tile previous = player.currentTile();
        Tile target = player.tileInDirection(Direction.DOWN);

        player.changeState(new MoveState(target, previous));
        player.process(0.3f);

        PlayerState state = player.getState();

        assert state instanceof DamageState;
    }

    @Test
    void moveOntoEnemyTest() {
        InputHandler inputHandler = new TestInputHandler(Direction.NONE);
        Player player = new Player(new Position(4, 3), testLevel5.getInstance(), inputHandler);

        Tile previous = player.currentTile();
        Tile target = player.tileInDirection(Direction.DOWN);

        player.changeState(new MoveState(target, previous));
        player.process(0.3f);

        PlayerState state = player.getState();

        assert state instanceof CaptureState;
    }
}