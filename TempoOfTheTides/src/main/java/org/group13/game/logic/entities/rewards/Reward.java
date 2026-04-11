package org.group13.game.logic.entities.rewards;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.tiles.Tile;

import java.util.ArrayList;

/**
 * Abstract base class for a reward
 */
public abstract class Reward extends Entity {
    ///  The amount to be added to the score on collecting this reward
    protected int rewardAmount;

    /**
     * Construct a new entity and place it on the {@link Tile} at the provided {@link Position}.
     *
     * @param sprite   the {@link Sprite} to use when drawing this entity
     * @param position the {@link Position} the new entity should be placed
     * @param level the {@link Level} the level that the reward is in
     * @param rewardAmount the amount of score this reward would give
     */
    public Reward(Sprite sprite, Position position, Level level, int rewardAmount) {
        super(sprite, position, level);
        this.rewardAmount = rewardAmount;
    }

    /**
     * Called before every frame of the game. Contains all logic related to the entity such as movement, collision, etc.
     *
     * @param delta the amount of time that has passed since the last frame
     */
    @Override
    public abstract void process(float delta);

    /**
     * Called when the reward is a key.
     *
     * @return the amount to be added to the score
     */
    public abstract int collect();

    /**
     * This is a global accessible helper function to find whether the player is on the tile or not.
     *
     * @param t The searched tile
     * @return  If the player exists, return true. If not, return false.
     */
    public boolean containsPlayer(Tile t){
        ArrayList<Entity> entities = t.getEntities();
        for (Entity entity : entities)
            if (entity instanceof Player)
                return true;
        return false;
    }
}
