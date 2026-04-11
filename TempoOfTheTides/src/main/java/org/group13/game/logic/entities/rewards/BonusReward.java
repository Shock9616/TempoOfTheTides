package org.group13.game.logic.entities.rewards;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.tiles.Tile;

import java.util.Random;

/**
 * A bonus reward shows up at a random time and then disappears after a set time. It is not required for completing a
 * {@link Level}.
 */
public class BonusReward extends Reward {
    private float lifeTime;
    private float startTime;

    /**
     * Construct a new entity and place it on the {@link Tile} at the provided {@link Position}.
     *
     * @param position the {@link Position} the new entity should be placed
     * @param level    the {@link Level} the new entity should be placed
     * @param rewardAmount the amount of score this reward would give
     * @param lifeTime the remaining exists time of this reward
     */
    public BonusReward(Position position, Level level, int rewardAmount, int lifeTime) {
        Sprite bonusReward_sprite = new Sprite(new Texture("textures/bonus reward.png"));
        super(bonusReward_sprite, position, level, rewardAmount);
        this.lifeTime = lifeTime;
        Random rand = new Random();
        this.startTime = rand.nextFloat(15);
    }

    /**
     * Called before every frame of the game. Contains all logic related to the entity such as movement, collision, etc.
     *
     * @param delta the amount of time that has passed since the last frame
     */
    @Override
    public void process(float delta) {
        if(startTime > 0) startTime -= delta;
        else {
            Level l = Level.getCurrentLevel();
            if (this.containsPlayer(this.currentTile())) {
                l.setScore(l.getScore() + this.rewardAmount);
                l.removeEntity(this);
            } else {
                this.lifeTime -= delta;
                if (this.lifeTime <= 0) l.removeEntity(this);
            }
        }
    }

    /**
     * Return the reward amount.
     */
    @Override
    public int collect() { return this.rewardAmount;}

    /**
     * Access method for lifeTime.
     *
     * @return the amount of time that the bonus reward should be visible for
     */
    public float getLifeTime() { return this.lifeTime;}

    /**
     * This method is used for checking the bonus reward should be appeared or not
     *
     * @return true if the reward has appeared, otherwise false
     */
    public boolean appeared(){ return this.startTime <= 0;}
}