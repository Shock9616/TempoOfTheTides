package org.group13.game.testLevels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.rewards.BonusReward;
import org.group13.game.music.MusicHandler;

public class testLevel3 extends Level {
    /**
     * Constructs a new test level with the specified dimensions.
     */
    protected testLevel3() {
        super(5, 5);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }
    /**
     * Returns the singleton instance as testLevel3.
     *
     * @return the current testLevel3 instance
     */
    public static testLevel3 getInstance() {
        if (!(instance instanceof testLevel3)) {
            changeLevel(new testLevel3());
        }
        return (testLevel3) instance;
    }

    /**
     * Defines the playable area and start/end tiles for testLevel3.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(4, 1);
        setEndTile(4, 4);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(4, 4, 0, 0, 4, 4, 2, 2);
    }

    @Override
    protected void spawnRewards() {
        placeBonusReward(4, 1, 25, 10);
    }

    @Override
    protected void spawnTraps() { }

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

    private void placeBonusReward(int x, int y, int amount, int lifeTime) {
        placeEntity(new BonusReward(new Position(x, y), this, amount, lifeTime), x, y);
    }
}
