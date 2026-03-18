package org.group13.game.logic.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.tiles.Tile;

public class Barrier extends Entity {

    /**
     * Construct a new entity and place it on the {@link Tile} at the provided {@link Position}.
     *
     * @param position the {@link Position} the new entity should be placed
     * @param level    the {@link Level} the new entity should be placed
     */
    public Barrier(Position position, Level level) {
        Sprite barrier_sprite = new Sprite(new Texture("textures/barrier.png"));
        super(barrier_sprite, position, level);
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
}
