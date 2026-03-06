package org.group13.game.logic.entities.rewards;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;

public class BonusReward extends Reward {
    private int lifeTime;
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
    public void process(float delta) {

    }

    /**
     * Called when the reward is a key.
     */
    @Override
    public void collect() {

    }

    /**
     * Called for I don't know.
     */
    public void destroy(){

    }
}
