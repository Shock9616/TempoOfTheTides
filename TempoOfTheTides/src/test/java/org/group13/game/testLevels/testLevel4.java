package org.group13.game.testLevels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.music.MusicHandler;

/**
 * Test tracing state enemy limited moving.
 */
public class testLevel4 extends Level {
    /**
     * Constructs a new test level with the specified dimensions.
     */
    protected testLevel4() {
        super(10, 10);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }
    /**
     * Returns the singleton instance as testLevel1.
     *
     * @return the current testLevel1 instance
     */
    public static testLevel4 getInstance() {
        if (!(instance instanceof testLevel4)) {
            changeLevel(new testLevel4());
        }
        return (testLevel4) instance;
    }

    /**
     * Defines the playable area and start/end tiles for testLevel1.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(4, 1);
        setEndTile(9, 9);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(4, 4, 0, 0, 4, 4, 2, 2);
    }

    @Override
    protected void spawnRewards() {}

    @Override
    protected void spawnTraps() {}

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

    private void placeBarrier(int x, int y) {
        placeEntity(new Barrier(new Position(x, y), this), x, y);
    }
}
