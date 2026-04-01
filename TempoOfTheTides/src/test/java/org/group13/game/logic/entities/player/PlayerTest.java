package org.group13.game.logic.entities.player;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import org.group13.game.Direction;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.player.playerState.CaptureState;
import org.group13.game.logic.entities.player.playerState.IdleState;
import org.group13.game.logic.entities.player.playerState.PlayerState;
import org.group13.game.logic.tiles.Tile;
import org.group13.game.testLevels.testLevel1;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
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

    // Getter/Setter tests

    @Test
    void getStateTest() {
        Player player = new Player(new Position(), testLevel1.getInstance(), new InputHandler());
        PlayerState state = player.getState();

        assert state instanceof IdleState;
    }

    @Test
    void getInputHandlerTest() {
        Player player = new Player(new Position(), testLevel1.getInstance(), new InputHandler());
        InputHandler inputHandler = player.getInputHandler();

        assert inputHandler != null;
    }

    @Test
    void changeStateTest() {
        Player player = new Player(new Position(), testLevel1.getInstance(), new InputHandler());
        player.changeState(new CaptureState());
        PlayerState state = player.getState();

        assert state instanceof CaptureState;
    }

    // tileInDirection() is where most logic in Player is. Everything else is either in Entity or PlayerStates

    @Test
    void tileInDirectionUpTest() {
        Player player = new Player(new Position(2, 2), testLevel1.getInstance(), new InputHandler());

        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();

        Tile tile = player.tileInDirection(Direction.UP);
        Tile compareTo = testLevel1.getInstance().getTileAt(playerX, playerY - 1);

        assertEquals(tile, compareTo);
    }

    @Test
    void tileInDirectionDownTest() {
        Player player = new Player(new Position(2, 2), testLevel1.getInstance(), new InputHandler());

        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();

        Tile tile = player.tileInDirection(Direction.DOWN);
        Tile compareTo = testLevel1.getInstance().getTileAt(playerX, playerY + 1);

        assertEquals(tile, compareTo);
    }

    @Test
    void tileInDirectionLeftTest() {
        Player player = new Player(new Position(2, 2), testLevel1.getInstance(), new InputHandler());

        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();

        Tile tile = player.tileInDirection(Direction.LEFT);
        Tile compareTo = testLevel1.getInstance().getTileAt(playerX - 1, playerY);

        assertEquals(tile, compareTo);
    }

    @Test
    void tileInDirectionRightTest() {
        Player player = new Player(new Position(2, 2), testLevel1.getInstance(), new InputHandler());

        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();

        Tile tile = player.tileInDirection(Direction.RIGHT);
        Tile compareTo = testLevel1.getInstance().getTileAt(playerX + 1, playerY);

        assertEquals(tile, compareTo);
    }

    @Test
    void tileInDirectionNoneTest() {
        Player player = new Player(new Position(2, 2), testLevel1.getInstance(), new InputHandler());

        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();

        Tile tile = player.tileInDirection(Direction.NONE);
        Tile compareTo = testLevel1.getInstance().getTileAt(playerX, playerY);

        assertEquals(tile, compareTo);
    }

    @Test
    void tileInDirectionAboveBorderTest() {
        Player player = new Player(new Position(0, 0), testLevel1.getInstance(), new InputHandler());

        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();

        Tile tile = player.tileInDirection(Direction.UP);
        Tile compareTo = testLevel1.getInstance().getTileAt(playerX, playerY);

        assertEquals(tile, compareTo);
    }

    @Test
    void tileInDirectionBelowBorderTest() {
        Player player = new Player(new Position(4, 4), testLevel1.getInstance(), new InputHandler());

        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();

        Tile tile = player.tileInDirection(Direction.DOWN);
        Tile compareTo = testLevel1.getInstance().getTileAt(playerX, playerY);

        assertEquals(tile, compareTo);
    }

    @Test
    void tileInDirectionPastLeftBorderTest() {
        Player player = new Player(new Position(0, 0), testLevel1.getInstance(), new InputHandler());

        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();

        Tile tile = player.tileInDirection(Direction.LEFT);
        Tile compareTo = testLevel1.getInstance().getTileAt(playerX, playerY);

        assertEquals(tile, compareTo);
    }

    @Test
    void tileInDirectionPastRightBorderTest() {
        Player player = new Player(new Position(4, 4), testLevel1.getInstance(), new InputHandler());

        int playerX = player.getPosition().getX();
        int playerY = player.getPosition().getY();

        Tile tile = player.tileInDirection(Direction.RIGHT);
        Tile compareTo = testLevel1.getInstance().getTileAt(playerX, playerY);

        assertEquals(tile, compareTo);
    }
}