package org.group13.game;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.logic.Position;

/**
 * An interface for objects that can be drawn to the screen
 */
public interface Drawable {
    /**
     * Returns the drawable object's {@link Sprite}
     *
     * @return the drawable object's {@link Sprite}
     */
    public Sprite getSprite();

    /**
     * Returns the drawable object's {@link Position}
     *
     * @return the drawable object's {@link Position}
     */
    public Position getPosition();
}
