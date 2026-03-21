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
 * Level 2 configuration.
 *
 * <p>Defines a larger grid and start/end tiles.</p>
 */
public class Level2 extends Level {

    /**
     * Constructs Level 2.
     */
    private Level2() {
        super(12, 12);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }

    /**
     * Returns the singleton instance as Level2.
     *
     * @return the current Level2 instance
     */
    public static Level2 getInstance() {
        if (!(instance instanceof Level2)) {
            changeLevel(new Level2());
        }
        return (Level2) instance;
    }

    /**
     * Defines the playable area and start/end tiles for Level 2.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(0, 0);
        setEndTile(width - 1, height - 1);
    }

    @Override
    protected void spawnEnemies() {
        placeEnemy(10,4, 7,2,11,6, 10, 4);
        placeEnemy(4,10,0,7,7,11, 4, 10);
    }

    @Override
    protected void spawnRewards() {
        placeRegularReward(1,11,10);
        placeRegularReward(9,0,10);
        placeRegularReward(10,6,10);
        placeRegularReward(0,7,10);


        placeBonusReward(7,3, 25, 8);
    }

    @Override
    protected void spawnTraps() {
        placeTrap(4,3, 1);
        placeTrap(5,9,1);
        placeTrap(9,6,1);
        placeTrap(8,11,1);
    }

    @Override
    protected void spawnBarriers() {
        placeBarrier(4,0);
        placeBarrier(8, 0);

        placeBarrier(8, 1);
        placeBarrier(9, 1);

        placeBarrier(2, 2);
        placeBarrier(6, 2);

        placeBarrier(2, 3);
        placeBarrier(3, 3);
        placeBarrier(5, 3);
        placeBarrier(6, 3);

        placeBarrier(6, 4);
        placeBarrier(7, 4);
        placeBarrier(9, 4);

        placeBarrier(4,5);
        placeBarrier(7, 5);
        placeBarrier(9, 5);
        placeBarrier(10, 5);

        placeBarrier(0, 6);
        placeBarrier(1, 6);
        placeBarrier(3,6);
        placeBarrier(4,6);
        placeBarrier(7, 6);

        placeBarrier(1,7);
        placeBarrier(9, 7);
        placeBarrier(10, 7);

        placeBarrier(6, 8);

        placeBarrier(1, 9);
        placeBarrier(3, 9);
        placeBarrier(4, 9);
        placeBarrier(6,9);
        placeBarrier(8, 9);
        placeBarrier(9, 9);

        placeBarrier(8, 10);

        placeBarrier(0,11);
        placeBarrier(3, 11);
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