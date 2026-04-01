package org.group13.game.testLevels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.rewards.BonusReward;
import org.group13.game.logic.entities.rewards.RegularReward;
import org.group13.game.music.MusicHandler;

public class testLevel2 extends Level {
    /**
     * Constructs a new test level with the specified dimensions.
     */
    protected testLevel2() {
        super(5, 5);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }
    /**
     * Returns the singleton instance as testLevel2.
     *
     * @return the current testLevel2 instance
     */
    public static testLevel2 getInstance() {
        if (!(instance instanceof testLevel2)) {
            changeLevel(new testLevel2());
        }
        return (testLevel2) instance;
    }

    /**
     * Defines the playable area and start/end tiles for testLevel2.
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
    protected void spawnRewards() {
        placeRegularReward(0, 0, 10);
    }

    @Override
    protected void spawnTraps() { }

    @Override
    protected void spawnBarriers() {
        placeBarrier(3, 3);
        placeBarrier(4, 2);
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

    private void placeRegularReward(int x, int y, int amount) {
        placeEntity(new RegularReward(new Position(x, y), this, amount), x, y);
    }
}
