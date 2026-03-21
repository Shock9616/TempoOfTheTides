package org.group13.game.levels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.rewards.BonusReward;
import org.group13.game.logic.entities.rewards.RegularReward;
import org.group13.game.music.MusicHandler;

/**
 * Level 3 configuration.
 *
 * <p>Final level layout with a rectangular grid.</p>
 */
public class Level3 extends Level {

    /**
     * Constructs Level 3.
     */
    private Level3() {
        super(15, 15);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("src/main/resources/music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }

    /**
     * Returns the singleton instance as Level3.
     *
     * @return the current Level3 instance
     */
    public static Level3 getInstance() {
        if (!(instance instanceof Level3)) {
            changeLevel(new Level3());
        }
        return (Level3) instance;
    }

    /**
     * Defines the playable area and start/end tiles for Level 3.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(0, 0);
        setEndTile(7, 7);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(5, 5, 2, 2, 7, 7, 5, 5);
        placeEnemy(9, 3, 7, 2, 12, 7, 9, 5);
        placeEnemy(5, 9, 2, 7, 7, 12, 5, 9);
        placeEnemy(9, 9, 7, 7, 12, 12, 9, 9);
    }

    @Override
    protected void spawnRewards() {
        // Regular rewards
        placeRegularReward(0, 6, 5);
        placeRegularReward(0, 14, 5);
        placeRegularReward(4, 7, 5);
        placeRegularReward(10, 7, 5);
        placeRegularReward(14, 0, 5);
        placeRegularReward(14, 8, 5);
        placeRegularReward(14, 14, 5);

        // Bonus reward
        placeBonusReward(10, 9, 25, 10);
    }

    @Override
    protected void spawnTraps() {
        placeTrap(2, 5, 2);
        placeTrap(4, 9, 2);
        placeTrap(5, 4, 2);
        placeTrap(5, 12, 2);
        placeTrap(9, 2, 2);
        placeTrap(9, 10, 2);
        placeTrap(10, 5, 2);
        placeTrap(12, 9, 2);

    }

    @Override
    protected void spawnBarriers() {
        // Row 0
        placeBarrier(0, 7);
        placeBarrier(0, 13);

        // Row 1
        placeBarrier(1, 1);
        placeBarrier(1, 7);

        // Row 2
        placeBarrier(2, 2);
        placeBarrier(2, 4);
        placeBarrier(2, 6);
        placeBarrier(2, 7);
        placeBarrier(2, 9);
        placeBarrier(2, 11);
        placeBarrier(2, 12);
        placeBarrier(2, 13);

        // Row 3
        placeBarrier(3, 2);

        // Row 4
        placeBarrier(4, 4);
        placeBarrier(4, 6);
        placeBarrier(4, 8);
        placeBarrier(4, 10);
        placeBarrier(4, 12);

        // Row 5
        placeBarrier(5, 2);

        // Row 6
        placeBarrier(6, 4);
        placeBarrier(6, 7);
        placeBarrier(6, 10);
        placeBarrier(6, 12);

        // Row 7
        placeBarrier(7, 0);
        placeBarrier(7, 1);
        placeBarrier(7, 2);
        placeBarrier(7, 6);
        placeBarrier(7, 12);
        placeBarrier(7, 13);
        placeBarrier(7, 14);

        // Row 8
        placeBarrier(8, 2);
        placeBarrier(8, 4);
        placeBarrier(8, 7);
        placeBarrier(8, 10);

        // Row 9
        placeBarrier(9, 12);

        // Row 10
        placeBarrier(10, 2);
        placeBarrier(10, 4);
        placeBarrier(10, 6);
        placeBarrier(10, 8);
        placeBarrier(10, 10);

        // Row 11
        placeBarrier(11, 12);

        // Row 12
        placeBarrier(12, 1);
        placeBarrier(12, 2);
        placeBarrier(12, 3);
        placeBarrier(12, 5);
        placeBarrier(12, 7);
        placeBarrier(12, 8);
        placeBarrier(12, 10);
        placeBarrier(12, 12);
        placeBarrier(12, 13);

        // Row 13
        placeBarrier(13, 7);

        // Row 14
        placeBarrier(14, 1);
        placeBarrier(14, 7);
        placeBarrier(14, 13);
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

    private void placeRegularReward(int x, int y, int amount) {
        placeEntity(new RegularReward(new Position(x, y), this, amount), x, y);
    }

    private void placeBonusReward(int x, int y, int amount, int lifeTime) {
        placeEntity(new BonusReward(new Position(x, y), this, amount, lifeTime), x, y);
    }
}