package org.group13.game.logic.entities;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.Drawable;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.tiles.Tile;

import java.util.UUID;

/**
 * Abstract base class for all entities in the game
 */
public abstract class Entity implements Drawable {
    ///  The level that the entity is in
    protected final Level level;
    private final UUID id;
    private Sprite sprite;
    ///  The Position of the entity
    protected Position position;

    /**
     * Construct a new entity and place it on the {@link Tile} at the provided {@link Position}.
     *
     * @param sprite   the {@link Sprite} to use when drawing this entity
     * @param position the {@link Position} the new entity should be placed
     * @param level the {@link Level} the level that the entity is in
     */
    public Entity(Sprite sprite, Position position, Level level) {
        this.id = UUID.randomUUID();
        this.sprite = sprite;
        this.position = position;
        this.level = level;
    }

    /**
     * Called before every frame of the game. Contains all logic related to the entity such as movement, collision, etc.
     *
     * @param delta the amount of time that has passed since the last frame
     */
    public abstract void process(float delta);

    /**
     * Uses the entity's {@link Position} to get a reference to the {@link Tile} it is currently on.
     *
     * @return a reference to the {@link Tile} the entity is currently on
     */
    public Tile currentTile() {
        return this.level.getTileAt(this.position.getX(), this.position.getY());
    }

    /**
     * Get the currently set {@link Sprite} for this entity
     *
     * @return the currently set {@link Sprite}
     */
    public Sprite getSprite() {
        return this.sprite;
    }

    /**
     * Set the entity's {@link Sprite} to the provided {@link Sprite}
     *
     * @param sprite the {@link Sprite} to set
     */
    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    /**
     * Get the {@link Position} of this entity
     *
     * @return this entity's {@link Position}
     */
    public Position getPosition() {
        return this.position;
    }

    /**
     * Return a reference to the {@link Level} this entity is in
     *
     * @return a reference to the entity's {@link Level}
     */
    public Level getLevel() {
        return this.level;
    }
}
