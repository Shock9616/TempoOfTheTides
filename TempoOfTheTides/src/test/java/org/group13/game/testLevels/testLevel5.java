package org.group13.game.testLevels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.rewards.BonusReward;
import org.group13.game.logic.entities.rewards.RegularReward;
import org.group13.game.music.MusicHandler;
import org.group13.game.testObjects.TestMusicHandler;

/**
 * Test containsPlayer and containsUnmovableEntities method.
 */
public class testLevel5 extends Level {
    /**
     * Constructs a new test level with the specified dimensions.
     */
    protected testLevel5() {
        super(10, 10);
        // Adding a test music handler for some player tests
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new TestMusicHandler(music, 100, 0.5);
        this.musicHandler.startLoop();
    }
    /**
     * Returns the singleton instance as testLevel1.
     *
     * @return the current testLevel1 instance
     */
    public static testLevel5 getInstance() {
        if (!(instance instanceof testLevel5)) {
            changeLevel(new testLevel5());
        }
        return (testLevel5) instance;
    }

    /**
     * Defines the playable area and start/end tiles for testLevel1.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(4, 5);
        setEndTile(9, 9);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(4, 4, 0, 0, 4, 4, 2, 2);
    }

    @Override
    protected void spawnRewards() {}

    @Override
    protected void spawnTraps() {
        placeTrap(2, 7, 1);
    }

    @Override
    protected void spawnBarriers() {
        placeBarrier(4, 3);
    }

    private void placeEnemy(int x, int y,
                            int startX, int startY,
                            int endX, int endY,
                            int midX, int midY) {
        placeEntity(
                new Enemy(
                        new Position(x, y),
                        this,
                        new Position(startX, startY),
                        new Position(endX, endY),
                        getTileAt(midX, midY)
                ),
                x,
                y
        );
    }

    private void placeTrap(int x, int y, int damage) {
        placeEntity(new Trap(new Position(x, y), this, damage), x, y);
    }

    private void placeBarrier(int x, int y) {
        placeEntity(new Barrier(new Position(x, y), this), x, y);
    }
}
