package org.group13.game.logic.tiles;

import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.rewards.Reward;

import java.util.ArrayList;

/**
 * Represents a tile in the game
 *
 * <p>A tile is the unit used for placing and locating {@linkplain Entity Entities} on the board. A tile can contain
 * nothing, a {@link Barrier}, a {@link Trap}, or a {@link Reward}. The {@link Player} and {@linkplain Enemy Enemies}
 * can also move onto any tile not containing a {@link Barrier}.</p>
 */
public class Tile {
    protected Position position;
    protected ArrayList<Entity> entities;

    /**
     * Constructs a new tile at the provided {@link Position} and with an empty list of {@linkplain Entity Entities}.
     *
     * @param position the {@link Position} of the tile
     */
    public Tile(Position position) {
        this.position = position;
        this.entities = new ArrayList<>();
    }

    /**
     * Returns a list of all {@linkplain Entity Entities} currently on this tile
     *
     * @return a list of {@linkplain Entity Entities}
     */
    public ArrayList<Entity> containsEntities() {
        return this.entities;
    }

    /**
     * Adds the provided {@link Entity} to the tile's {@code entities} list.
     *
     * @param entity the entity to add to the list
     */
    public void addEntity(Entity entity) {
        this.entities.add(entity);
    }

    /**
     * Removes the requested {@link Entity} from the tile's {@code entities} list.
     *
     * @param entity the entity to remove from the list
     */
    public void removeEntity(Entity entity) {
        this.entities.remove(entity);
    }
}
