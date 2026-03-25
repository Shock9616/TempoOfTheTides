package org.group13.game.testLevels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.music.MusicHandler;

/**
 * Test tracing state enemy anime logic
 */
public class testLevel9 extends Level {
    /**
     * Constructs a new test level with the specified dimensions.
     */
    protected testLevel9() {
        super(10, 10);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }
    /**
     * Returns the singleton instance as testLevel9.
     *
     * @return the current testLevel9 instance
     */
    public static testLevel9 getInstance() {
        if (!(instance instanceof testLevel9)) {
            changeLevel(new testLevel9());
        }
        return (testLevel9) instance;
    }

    /**
     * Defines the playable area and start/end tiles for testLevel9.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(5, 5);
        setEndTile(9, 9);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(3, 7, 0, 0, 9, 9, 5, 5);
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
