package org.group13.game.logic.entities.rewards;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;

public class RegularReward extends Reward {
    public RegularReward(Sprite sprite, Position position, Level level, int rewardAmount) { super(sprite, position, level, rewardAmount);}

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
    public void process(float delta) {}

    /**
     * Return the reward amount.
     */
    @Override
    public int collect() {return this.rewardAmount;}
}
