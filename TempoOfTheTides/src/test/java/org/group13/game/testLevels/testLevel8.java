package org.group13.game.testLevels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.music.MusicHandler;

/**
 * Test normal state enemy anime logic
 */
public class testLevel8 extends Level {
    /**
     * Constructs a new test level with the specified dimensions.
     */
    protected testLevel8() {
        super(10, 10);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }
    /**
     * Returns the singleton instance as testLevel8.
     *
     * @return the current testLevel8 instance
     */
    public static testLevel8 getInstance() {
        if (!(instance instanceof testLevel8)) {
            changeLevel(new testLevel8());
        }
        return (testLevel8) instance;
    }

    /**
     * Defines the playable area and start/end tiles for testLevel8.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(0, 0);
        setEndTile(9, 9);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(9, 9, 0, 0, 9, 9, 5, 5);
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
