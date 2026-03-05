package org.group13.game.logic.entities;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;

public class Trap extends Entity {
    int damage;
    public Trap(Position position, Level level, Sprite sprite, int damage) {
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
     * Called for I don't know.
     */
    public int dealDamage() {
        return this.damage;
    }
}
