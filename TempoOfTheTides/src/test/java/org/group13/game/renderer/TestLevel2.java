package org.group13.game.renderer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.levels.Level;
import org.group13.game.music.MusicHandler;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.rewards.BonusReward;
import org.group13.game.logic.entities.rewards.RegularReward;

/**
 * Level 2.
 *
 * <p>Basic level with enemies, traps, barriers, and rewards.</p>
 */
public class TestLevel2 extends Level {
    private TestLevel2() {
        super(10, 10);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }

    public static TestLevel2 getInstance() {
        if (!(instance instanceof TestLevel2)) {
            changeLevel(new TestLevel2());
        }
        return (TestLevel2) instance;
    }

    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(0, 0);
        setEndTile(width - 1, height - 1);
    }

    @Override
    protected void spawnEnemies() {
        // spawn enemy at (2,3)
        // moves inside (1,2) to (4,5)
        // returns to (2,3) if outside
        placeEnemy(2, 3, 1, 2, 4, 5, 2, 3);
    }

    @Override
    protected void spawnRewards() {
        // Regular rewards
        placeRegularReward(4, 5, 10);
        placeRegularReward(8, 1, 10);

        // Bonus reward
        placeBonusReward(6, 2, 25, 10);
    }

    @Override
    protected void spawnTraps() {
        // Trap positions
        placeTrap(2, 7, 1);
        placeTrap(5, 5, 1);
    }

    @Override
    protected void spawnBarriers() {
        // Row 0
        placeBarrier(3, 0);
        placeBarrier(4, 0);
        placeBarrier(7, 0);
        placeBarrier(8, 0);

        // Row 1
        placeBarrier(3, 1);
        placeBarrier(7, 1);

        // Row 2
        placeBarrier(1, 2);
        placeBarrier(2, 2);
        placeBarrier(3, 2);
        placeBarrier(5, 2);
        placeBarrier(7, 2);
        placeBarrier(8, 2);

        // Row 3
        placeBarrier(1, 3);
        placeBarrier(5, 3);
        placeBarrier(7, 3);

        // Row 4
        placeBarrier(3, 4);
        placeBarrier(5, 4);

        // Row 5
        placeBarrier(1, 5);
        placeBarrier(7, 5);

        // Row 6
        placeBarrier(1, 6);
        placeBarrier(3, 6);
        placeBarrier(4, 6);
        placeBarrier(5, 6);
        placeBarrier(6, 6);
        placeBarrier(7, 6);
        placeBarrier(8, 6);

        // Row 7
        placeBarrier(3, 7);

        // Row 8
        placeBarrier(7, 8);
        placeBarrier(8, 8);

        // Row 9
        placeBarrier(1, 9);
        placeBarrier(2, 9);
        placeBarrier(5, 9);
        placeBarrier(6, 9);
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