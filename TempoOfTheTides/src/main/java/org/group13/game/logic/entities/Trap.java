package org.group13.game.logic.entities;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.tiles.Tile;

public class Trap extends Entity {
    private final int damage;

    /**
     * Construct a new entity and place it on the {@link Tile} at the provided {@link Position}.
     *
     * @param sprite   the {@link Sprite} to use when drawing this entity
     * @param position the {@link Position} the new entity should be placed
     * @param damage   the damage this trap would cause
     */
    public Trap(Position position, Sprite sprite, Level level, int damage) {
        super(sprite, position, level);
        this.damage = damage;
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
    public void process(float delta) {}

    /**
     * Return the damage this trap should handle.
     *
     * @return the damage variable.
     */
    public int dealDamage() {
        return this.damage;
    }
}
