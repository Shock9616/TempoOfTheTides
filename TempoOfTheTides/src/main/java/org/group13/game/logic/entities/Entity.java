package org.group13.game.logic.entities;

import org.group13.game.logic.Position;
import org.group13.game.logic.tiles.Tile;

import java.util.UUID;

/**
 * Abstract base class for all entities in the game
 */
public abstract class Entity {
    private final UUID id;
    protected Position position;

    /**
     * Construct a new entity and place it at the origin.
     */
    public Entity() {
        this.id = UUID.randomUUID();
        this.position = new Position();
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
    protected Tile currentTile() {
        return new Tile(); // TODO: Actually get tile based on the position
    }
}
