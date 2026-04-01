package org.group13.game.testLevels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Trap;
import org.group13.game.music.MusicHandler;

public class testLevel6 extends Level {
    /**
     * Constructs a new test level with the specified dimensions.
     */
    protected testLevel6() {
        super(10, 10);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }
    /**
     * Returns the singleton instance as testLevel6.
     *
     * @return the current testLevel6 instance
     */
    public static testLevel6 getInstance() {
        if (!(instance instanceof testLevel6)) {
            changeLevel(new testLevel6());
        }
        return (testLevel6) instance;
    }

    /**
     * Defines the playable area and start/end tiles for testLevel6.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(8, 9);
        setEndTile(9, 9);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(4, 4, 0, 0, 9, 9, 5, 5);
        placeEnemy(5, 4, 0, 0, 9, 9, 5, 5);
    }

    @Override
    protected void spawnRewards() {}

    @Override
    protected void spawnTraps() {
        placeTrap(0, 0, 1);
    }

    @Override
    protected void spawnBarriers() {
        placeBarrier(4, 3);
        placeBarrier(4, 5);
        placeBarrier(3, 4);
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
