package org.group13.game.logic.entities.rewards;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.tiles.Tile;

/**
 * A regular reward is spawned at the beginning of the level and stays until it is collected. It is required for
 * completing a {@link Level}.
 */
public class RegularReward extends Reward {

    /**
     * Construct a new entity and place it on the {@link Tile} at the provided {@link Position}.
     *
     * @param position the {@link Position} the new entity should be placed
     * @param level    the {@link Level} the new entity should be placed
     * @param rewardAmount the amount of score this reward would give
     */
    public RegularReward(Position position, Level level, int rewardAmount) {
        Sprite regularReward_sprite = new Sprite(new Texture("textures/reward.png"));
        super(regularReward_sprite, position, level, rewardAmount);
    }

    /**
     * Called before every frame of the game. Contains all logic related to the entity such as movement, collision, etc.
     *
     * @param delta the amount of time that has passed since the last frame
     */
    @Override
    public void process(float delta) {
        Level l = Level.getCurrentLevel();
        if(this.containsPlayer(this.currentTile())) {
            l.setScore(l.getScore() + this.rewardAmount);
            l.removeEntity(this);
        }
    }

    /**
     * Return the reward amount.
     */
    @Override
    public int collect() {return this.rewardAmount;}
}
