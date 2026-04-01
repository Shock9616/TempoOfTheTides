package org.group13.game.levels;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.rewards.BonusReward;
import org.group13.game.logic.entities.rewards.RegularReward;
import org.group13.game.logic.tiles.EndTile;
import org.group13.game.logic.tiles.StartTile;
import org.group13.game.logic.tiles.Tile;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Level3.
 */
class Level3Test {

    private Level3 level;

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
     * Set up Level3.
     */
    @BeforeEach
    void setUp() {
        level = Level3.getInstance();
    }

    /**
     * Test dimensions.
     */
    @Test
    void dimensions_areCorrect() {
        assertEquals(15, level.getWidth());
        assertEquals(15, level.getHeight());
    }

    /**
     * Test start tile.
     */
    @Test
    void startTile_isCorrect() {
        Tile startTile = level.getTileAt(0, 0);
        assertNotNull(startTile);
        assertTrue(startTile instanceof StartTile);
    }

    /**
     * Test end tile.
     */
    @Test
    void endTile_isCorrect() {
        Tile endTile = level.getTileAt(7, 7);
        assertNotNull(endTile);
        assertTrue(endTile instanceof EndTile);
    }

    /**
     * Test playable area.
     */
    @Test
    void playableArea_isWholeBoard() {
        assertEquals(0, level.getPlayableAreaStart().getX());
        assertEquals(0, level.getPlayableAreaStart().getY());
        assertEquals(14, level.getPlayableAreaEnd().getX());
        assertEquals(14, level.getPlayableAreaEnd().getY());
    }

    /**
     * Test player spawn.
     */
    @Test
    void player_spawnsOnStartTile() {
        Tile startTile = level.getTileAt(0, 0);

        boolean foundPlayer = false;
        for (Entity entity : startTile.getEntities()) {
            if (entity instanceof Player) {
                foundPlayer = true;
                break;
            }
        }

        assertTrue(foundPlayer);
    }

    /**
     * Test enemy count.
     */
    @Test
    void hasExactlyFourEnemies() {
        int count = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof Enemy) {
                count++;
            }
        }
        assertEquals(4, count);
    }

    /**
     * Test regular reward count.
     */
    @Test
    void hasExactlySevenRegularRewards() {
        int count = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof RegularReward) {
                count++;
            }
        }
        assertEquals(7, count);
    }

    /**
     * Test bonus reward count.
     */
    @Test
    void hasExactlyOneBonusReward() {
        int count = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof BonusReward) {
                count++;
            }
        }
        assertEquals(1, count);
    }

    /**
     * Test trap count.
     */
    @Test
    void hasExactlyEightTraps() {
        int count = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof Trap) {
                count++;
            }
        }
        assertEquals(8, count);
    }

    /**
     * Test barrier count.
     */
    @Test
    void hasExactlyFiftyFourBarriers() {
        int count = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof Barrier) {
                count++;
            }
        }
        assertEquals(54, count);
    }

    /**
     * Test total entity count.
     */
    @Test
    void totalEntityCount_isCorrect() {
        assertEquals(75, level.getEntities().length);
    }

    /**
     * Test enemy positions.
     */
    @Test
    void enemies_existAtExpectedPositions() {
        assertTrue(tileContainsEnemy(level.getTileAt(5, 5)));
        assertTrue(tileContainsEnemy(level.getTileAt(9, 3)));
        assertTrue(tileContainsEnemy(level.getTileAt(5, 9)));
        assertTrue(tileContainsEnemy(level.getTileAt(9, 9)));
    }

    /**
     * Test trap positions.
     */
    @Test
    void traps_existAtExpectedPositions() {
        assertTrue(tileContainsTrap(level.getTileAt(2, 6)));
        assertTrue(tileContainsTrap(level.getTileAt(4, 9)));
        assertTrue(tileContainsTrap(level.getTileAt(5, 4)));
        assertTrue(tileContainsTrap(level.getTileAt(6, 12)));
        assertTrue(tileContainsTrap(level.getTileAt(8, 2)));
        assertTrue(tileContainsTrap(level.getTileAt(9, 10)));
        assertTrue(tileContainsTrap(level.getTileAt(10, 5)));
        assertTrue(tileContainsTrap(level.getTileAt(12, 8)));
    }

    /**
     * Test reward positions.
     */
    @Test
    void rewards_existAtExpectedPositions() {
        assertTrue(tileContainsRegularReward(level.getTileAt(0, 6)));
        assertTrue(tileContainsRegularReward(level.getTileAt(0, 14)));
        assertTrue(tileContainsRegularReward(level.getTileAt(4, 7)));
        assertTrue(tileContainsRegularReward(level.getTileAt(10, 7)));
        assertTrue(tileContainsRegularReward(level.getTileAt(14, 0)));
        assertTrue(tileContainsRegularReward(level.getTileAt(14, 8)));
        assertTrue(tileContainsRegularReward(level.getTileAt(14, 14)));
        assertTrue(tileContainsBonusReward(level.getTileAt(10, 9)));
    }

    /**
     * Test barrier positions.
     */
    @Test
    void barriers_existAtSampleExpectedPositions() {
        assertTrue(tileContainsBarrier(level.getTileAt(0, 7)));
        assertTrue(tileContainsBarrier(level.getTileAt(2, 11)));
        assertTrue(tileContainsBarrier(level.getTileAt(4, 10)));
        assertTrue(tileContainsBarrier(level.getTileAt(7, 14)));
        assertTrue(tileContainsBarrier(level.getTileAt(10, 8)));
        assertTrue(tileContainsBarrier(level.getTileAt(12, 12)));
        assertTrue(tileContainsBarrier(level.getTileAt(14, 13)));
    }

    /**
     * Test open tiles.
     */
    @Test
    void someOpenTiles_doNotContainBarriers() {
        assertFalse(tileContainsBarrier(level.getTileAt(0, 0)));
        assertFalse(tileContainsBarrier(level.getTileAt(1, 5)));
        assertFalse(tileContainsBarrier(level.getTileAt(5, 6)));
        assertFalse(tileContainsBarrier(level.getTileAt(11, 11)));
        assertFalse(tileContainsBarrier(level.getTileAt(14, 14)));
    }

    /**
     * Check barrier.
     */
    private boolean tileContainsBarrier(Tile tile) {
        for (Entity entity : tile.getEntities()) {
            if (entity instanceof Barrier) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check enemy.
     */
    private boolean tileContainsEnemy(Tile tile) {
        for (Entity entity : tile.getEntities()) {
            if (entity instanceof Enemy) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check trap.
     */
    private boolean tileContainsTrap(Tile tile) {
        for (Entity entity : tile.getEntities()) {
            if (entity instanceof Trap) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check regular reward.
     */
    private boolean tileContainsRegularReward(Tile tile) {
        for (Entity entity : tile.getEntities()) {
            if (entity instanceof RegularReward) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check bonus reward.
     */
    private boolean tileContainsBonusReward(Tile tile) {
        for (Entity entity : tile.getEntities()) {
            if (entity instanceof BonusReward) {
                return true;
            }
        }
        return false;
    }
}