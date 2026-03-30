package org.group13.game.testLevels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Trap;
import org.group13.game.music.MusicHandler;

/**
 * Test normal state enemy moving.
 */
public class testLevel0 extends Level {
    /**
     * Constructs a new test level with the specified dimensions.
     */
    protected testLevel0() {
        super(5, 5);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }
    /**
     * Returns the singleton instance as testLevel1.
     *
     * @return the current testLevel1 instance
     */
    public static testLevel0 getInstance() {
        if (!(instance instanceof testLevel0)) {
            changeLevel(new testLevel0());
        }
        return (testLevel0) instance;
    }

    /**
     * Defines the playable area and start/end tiles for testLevel1.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(0, 0);
        setEndTile(4, 4);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(4, 3, 0, 0, 4, 4, 2, 2);
    }

    @Override
    protected void spawnRewards() {}

    @Override
    protected void spawnTraps() {
        placeTrap(2, 2, 1);
    }

    @Override
    protected void spawnBarriers() {}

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
}
