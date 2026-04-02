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
 * Level 1.
 *
 * <p>Basic level with enemies, traps, barriers, and rewards.</p>
 */
public class TestLevel1 extends Level {
    private TestLevel1() {
        super(2, 2);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }

    public static TestLevel1 getInstance() {
        if (!(instance instanceof TestLevel1)) {
            changeLevel(new TestLevel1());
        }
        return (TestLevel1) instance;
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
        //placeEnemy(2, 3, 1, 2, 4, 5, 2, 3);
    }

    @Override
    protected void spawnRewards() {
        // Bonus reward
        placeBonusReward(1, 1, 25, 10);
    }

    @Override
    protected void spawnTraps() {
        // Trap positions
        placeTrap(1, 0, 1);
    }

    @Override
    protected void spawnBarriers() {
        // Row 0
        placeBarrier(0, 1);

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