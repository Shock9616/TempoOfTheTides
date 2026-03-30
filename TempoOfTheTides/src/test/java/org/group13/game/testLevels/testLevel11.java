package org.group13.game.testLevels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.music.MusicHandler;

/**
 * Test enemy back to range logic
 */
public class testLevel11 extends Level {
    /**
     * Constructs a new test level with the specified dimensions.
     */
    protected testLevel11() {
        super(10, 10);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }
    /**
     * Returns the singleton instance as testLevel11.
     *
     * @return the current testLevel11 instance
     */
    public static testLevel11 getInstance() {
        if (!(instance instanceof testLevel11)) {
            changeLevel(new testLevel11());
        }
        return (testLevel11) instance;
    }

    /**
     * Defines the playable area and start/end tiles for testLevel11.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(2, 8);
        setEndTile(9, 9);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(6, 5, 7, 0, 9, 9, 8, 5);
    }

    @Override
    protected void spawnRewards() {}

    @Override
    protected void spawnTraps() {}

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
}
