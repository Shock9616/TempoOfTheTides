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
    private final UUID id;
    protected final Level level;
    protected Position position;
    private Sprite sprite;

    /**
     * Construct a new entity and place it at the origin.
     */
    public Entity(Level level, Sprite sprite) {
        this.id = UUID.randomUUID();
        this.position = new Position();
        this.level = level;
        this.sprite = sprite;
    }

    /**
     * Construct a new entity and place it on the tile at the provided position.
     *
     * @param position the position the new entity should be placed
     */
    public Entity(Position position, Level level) {
        this.id = UUID.randomUUID();
        this.position = position;
        this.level = level;
        // TODO: Add entity to tile at position
    }

    /**
     * Called when an entity is done being loaded into the game.
     */
    public abstract void ready();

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
        return new Tile(this.position); // TODO: Actually get tile based on the position
    }

    public Sprite getSprite() {
        return this.sprite;
    }

    public Position getPosition() {
        return this.position;
    }
}
