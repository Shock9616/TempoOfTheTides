package org.group13.game.logic.entities.rewards;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;

public class BonusReward extends Reward {
    private float lifeTime;

    /**
     * Constructor
     */
    public BonusReward(Sprite sprite, Position position, Level level, int rewardAmount, int lifeTime) {
        super(sprite, position, level, rewardAmount);
        this.lifeTime = lifeTime;
    }

    /**
     * Called when an entity is done being loaded into the game.
     */
    @Override
    public void ready() {}

    /**
     * Called before every frame of the game. Contains all logic related to the entity such as movement, collision, etc.
     *
     * @param delta the amount of time that has passed since the last frame
     */
    @Override
    public void process(float delta) { this.lifeTime -= delta;}

    /**
     * Return the reward amount.
     */
    @Override
    public int collect() { return this.rewardAmount;}

    /**
     * Access method for lifeTime.
     */
    public float getLifeTime() { return this.lifeTime;}

    /**
     * Rewrite method for lifeTime.
     */
    public void setLifeTime(int lifeTime) { this.lifeTime = lifeTime;}
}
