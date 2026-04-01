package org.group13.game.levels;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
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
 * Test Level1.
 */
class Level1Test {

    private Level1 level;

    /**
     * Basic setting.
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
     * Set up Level1.
     */
    @BeforeEach
    void setUp() {
        level = Level1.getInstance();
    }

    /**
     * Test dimensions.
     */
    @Test
    void dimensions_areCorrect() {
        assertEquals(10, level.getWidth());
        assertEquals(10, level.getHeight());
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
        Tile endTile = level.getTileAt(9, 9);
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
        assertEquals(9, level.getPlayableAreaEnd().getX());
        assertEquals(9, level.getPlayableAreaEnd().getY());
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
    void hasExactlyOneEnemy() {
        int count = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof Enemy) {
                count++;
            }
        }
        assertEquals(1, count);
    }

    /**
     * Test regular reward count.
     */
    @Test
    void hasExactlyTwoRegularRewards() {
        int count = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof RegularReward) {
                count++;
            }
        }
        assertEquals(2, count);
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
    void hasExactlyTwoTraps() {
        int count = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof Trap) {
                count++;
            }
        }
        assertEquals(2, count);
    }

    /**
     * Test barrier count.
     */
    @Test
    void hasExactlyThirtyThreeBarriers() {
        int count = 0;
        for (Entity entity : level.getEntities()) {
            if (entity instanceof Barrier) {
                count++;
            }
        }
        assertEquals(33, count);
    }

    /**
     * Test total entity count.
     */
    @Test
    void totalEntityCount_isCorrect() {
        assertEquals(40, level.getEntities().length);
    }

    /**
     * Test enemy position.
     */
    @Test
    void enemy_existsAtExpectedPosition() {
        Tile tile = level.getTileAt(2, 3);

        boolean foundEnemy = false;
        for (Entity entity : tile.getEntities()) {
            if (entity instanceof Enemy) {
                foundEnemy = true;
                break;
            }
        }

        assertTrue(foundEnemy);
    }

    /**
     * Test trap positions.
     */
    @Test
    void traps_existAtExpectedPositions() {
        Tile trapTile1 = level.getTileAt(2, 7);
        Tile trapTile2 = level.getTileAt(5, 5);

        boolean foundTrap1 = false;
        boolean foundTrap2 = false;

        for (Entity entity : trapTile1.getEntities()) {
            if (entity instanceof Trap) {
                foundTrap1 = true;
                break;
            }
        }

        for (Entity entity : trapTile2.getEntities()) {
            if (entity instanceof Trap) {
                foundTrap2 = true;
                break;
            }
        }

        assertTrue(foundTrap1);
        assertTrue(foundTrap2);
    }

    /**
     * Test reward positions.
     */
    @Test
    void rewards_existAtExpectedPositions() {
        Tile regularReward1 = level.getTileAt(4, 5);
        Tile regularReward2 = level.getTileAt(8, 1);
        Tile bonusReward = level.getTileAt(6, 2);

        boolean foundRegular1 = false;
        boolean foundRegular2 = false;
        boolean foundBonus = false;

        for (Entity entity : regularReward1.getEntities()) {
            if (entity instanceof RegularReward) {
                foundRegular1 = true;
                break;
            }
        }

        for (Entity entity : regularReward2.getEntities()) {
            if (entity instanceof RegularReward) {
                foundRegular2 = true;
                break;
            }
        }

        for (Entity entity : bonusReward.getEntities()) {
            if (entity instanceof BonusReward) {
                foundBonus = true;
                break;
            }
        }

        assertTrue(foundRegular1);
        assertTrue(foundRegular2);
        assertTrue(foundBonus);
    }

    /**
     * Test barrier positions.
     */
    @Test
    void barriers_existAtSampleExpectedPositions() {
        assertTrue(tileContainsBarrier(level.getTileAt(3, 0)));
        assertTrue(tileContainsBarrier(level.getTileAt(1, 2)));
        assertTrue(tileContainsBarrier(level.getTileAt(5, 4)));
        assertTrue(tileContainsBarrier(level.getTileAt(8, 6)));
        assertTrue(tileContainsBarrier(level.getTileAt(1, 9)));
    }

    /**
     * Test open tiles.
     */
    @Test
    void someOpenTiles_doNotContainBarriers() {
        assertFalse(tileContainsBarrier(level.getTileAt(0, 0)));
        assertFalse(tileContainsBarrier(level.getTileAt(2, 1)));
        assertFalse(tileContainsBarrier(level.getTileAt(4, 4)));
        assertFalse(tileContainsBarrier(level.getTileAt(9, 9)));
    }

    /**
     * Check if tile has barrier.
     *
     * @param tile the tile to check
     * @return true if barrier exists
     */
    private boolean tileContainsBarrier(Tile tile) {
        for (Entity entity : tile.getEntities()) {
            if (entity instanceof Barrier) {
                return true;
            }
        }
        return false;
    }
}