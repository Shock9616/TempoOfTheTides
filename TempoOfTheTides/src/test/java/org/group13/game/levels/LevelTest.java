package org.group13.game.levels;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.tiles.EndTile;
import org.group13.game.logic.tiles.StartTile;
import org.group13.game.logic.tiles.Tile;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Level base class.
 */
class LevelTest {

    private TestableLevel level;

    /**
     * Basic setup.
     */
    @BeforeAll
    static void setUpLibGDX() {
        new HeadlessApplication(new ApplicationAdapter() {});

        Gdx.files = new HeadlessFiles();
        Gdx.gl = (GL20) Proxy.newProxyInstance(
                GL20.class.getClassLoader(),
                new Class[]{GL20.class},
                (proxy, method, args) -> {
                    String name = method.getName();

                    if (name.equals("glGenTexture")) return 1;

                    Class<?> returnType = method.getReturnType();
                    if (returnType == int.class) return 0;
                    if (returnType == boolean.class) return false;
                    if (returnType == float.class) return 0f;
                    if (returnType == double.class) return 0d;
                    if (returnType == long.class) return 0L;

                    return null;
                }
        );
        Gdx.gl20 = Gdx.gl;
    }

    /**
     * Set up test level.
     */
    @BeforeEach
    void setUp() {
        level = new TestableLevel();
    }

    /**
     * Simple test level.
     */
    private static class TestableLevel extends Level {

        /**
         * Create test level.
         */
        protected TestableLevel() {
            super(5, 4);
        }

        /**
         * Build layout.
         */
        @Override
        protected void buildLayout() {
            setPlayableArea(1, 1, 3, 2);
            setStartTile(0, 0);
            setEndTile(4, 3);
        }

        /** No enemies. */
        @Override
        protected void spawnEnemies() {}

        /** No rewards. */
        @Override
        protected void spawnRewards() {}

        /** No traps. */
        @Override
        protected void spawnTraps() {}

        /** No barriers. */
        @Override
        protected void spawnBarriers() {}
    }

    /**
     * Test dimensions.
     */
    @Test
    void constructor_setsWidthAndHeight() {
        assertEquals(5, level.getWidth());
        assertEquals(4, level.getHeight());
    }

    /**
     * Test initial score.
     */
    @Test
    void constructor_initializesScoreToFive() {
        assertEquals(5, level.getScore());
    }

    /**
     * Test setScore.
     */
    @Test
    void setScore_updatesScore() {
        level.setScore(12);
        assertEquals(12, level.getScore());
    }

    /**
     * Test addScore.
     */
    @Test
    void addScore_increasesScore() {
        level.addScore(3);
        assertEquals(8, level.getScore());
    }

    /**
     * Test score floor.
     */
    @Test
    void addScore_doesNotLetScoreGoBelowZero() {
        level.addScore(-100);
        assertEquals(0, level.getScore());
    }

    /**
     * Test resetScore.
     */
    @Test
    void resetScore_setsScoreToZero() {
        level.resetScore();
        assertEquals(0, level.getScore());
    }

    /**
     * Test playable area coords.
     */
    @Test
    void buildLayout_setsPlayableAreaPositions() {
        assertEquals(1, level.getPlayableAreaStart().getX());
        assertEquals(1, level.getPlayableAreaStart().getY());
        assertEquals(3, level.getPlayableAreaEnd().getX());
        assertEquals(2, level.getPlayableAreaEnd().getY());
    }

    /**
     * Test playable tiles.
     */
    @Test
    void buildLayout_setsPlayableAreaTiles() {
        assertSame(level.getTileAt(1, 1), level.getPlayableAreaStartTile());
        assertSame(level.getTileAt(3, 2), level.getPlayableAreaEndTile());
    }

    /**
     * Test valid tile.
     */
    @Test
    void getTileAt_returnsCorrectTileForValidCoordinates() {
        Tile tile = level.getTileAt(2, 1);

        assertNotNull(tile);
        assertEquals(2, tile.getPosition().getX());
        assertEquals(1, tile.getPosition().getY());
    }

    /**
     * Test invalid tile.
     */
    @Test
    void getTileAt_returnsNullForOutOfBoundsCoordinates() {
        assertNull(level.getTileAt(-1, 0));
        assertNull(level.getTileAt(0, -1));
        assertNull(level.getTileAt(5, 0));
        assertNull(level.getTileAt(0, 4));
    }

    /**
     * Test all tiles.
     */
    @Test
    void getTiles_returnsAllTiles() {
        Tile[] tiles = level.getTiles();
        assertEquals(20, tiles.length);
    }

    /**
     * Test player count.
     */
    @Test
    void constructor_spawnsExactlyOnePlayer() {
        int playerCount = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof Player) {
                playerCount++;
            }
        }
        assertEquals(1, playerCount);
    }

    /**
     * Test player start tile.
     */
    @Test
    void startTile_containsPlayerAfterConstruction() {
        Tile startTile = level.getTileAt(0, 0);

        boolean foundPlayer = false;
        for (Entity entity : startTile.getEntities()) {
            if (entity instanceof Player) {
                foundPlayer = true;
                break;
            }
        }

        assertTrue(foundPlayer);
        assertTrue(startTile instanceof StartTile);
    }

    /**
     * Test end tile.
     */
    @Test
    void endTile_isPlacedCorrectly() {
        Tile endTile = level.getTileAt(4, 3);
        assertTrue(endTile instanceof EndTile);
    }

    /**
     * Test lose state.
     */
    @Test
    void lose_setsLostStateToTrue() {
        assertFalse(level.isLost());
        level.lose();
        assertTrue(level.isLost());
    }

    /**
     * Test distance (coords).
     */
    @Test
    void getDistance_withCoordinates_returnsManhattanDistance() {
        assertEquals(7, level.getDistance(0, 0, 4, 3));
    }

    /**
     * Test distance (positions).
     */
    @Test
    void getDistance_withPositions_returnsManhattanDistance() {
        Position a = new Position(1, 1);
        Position b = new Position(4, 3);

        assertEquals(5, level.getDistance(a, b));
    }

    /**
     * Test trace distance.
     */
    @Test
    void getTraceDistance_returnsExpectedValueForMapSize() {
        assertEquals(3, level.getTraceDistance());
    }
}