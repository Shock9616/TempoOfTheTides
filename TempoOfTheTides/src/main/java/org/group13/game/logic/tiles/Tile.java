package org.group13.game.logic.tiles;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.Drawable;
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
public class Tile implements Drawable {
    /// The {@link Sprite} for this tile
    protected Sprite sprite;
    /// The {@link Position} for this tile
    protected Position position;
    ///  The {@linkplain Entity Entities} currently on this tile
    protected ArrayList<Entity> entities;

    /**
     * Constructs a new tile at the provided {@link Position} and with an empty list of {@linkplain Entity Entities}.
     *
     * @param position the {@link Position} of the tile
     */
    public Tile(Position position) {
        this.position = position;
        this.entities = new ArrayList<>();

        Texture tileTexture = new Texture("textures/floor.png");
        this.sprite = new Sprite(tileTexture);
    }

    /**
     * Returns a list of all {@linkplain Entity Entities} currently on this tile
     *
     * @return a list of {@linkplain Entity Entities}
     */
    public ArrayList<Entity> getEntities() {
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

    /**
     * Check the requested {@link Entity} exist or not from the tile's {@code entities} list.
     *
     * @param entity the entity to remove from the list
     * @return true if the tile contains the provided {@link Entity}, otherwise false
     */
    public boolean containEntity(Entity entity) {
        return this.entities.contains(entity);
    }

    /**
     * Check if the tile contains any instances of the given class.
     *
     * @param clazz the class to check for instances of
     * @return true if the tile contains an instance of the class, otherwise false
     */
    public boolean containsInstanceOf(Class<?> clazz) {
        for (Entity e : this.entities) {
            if (clazz.isInstance(e)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Sprite getSprite() {
        return this.sprite;
    }

    /**
     * Returns the {@link Position} of this tile
     *
     * @return the {@link Position} of this tile
     */
    public Position getPosition() {
        return this.position;
    }
}
