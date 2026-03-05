package org.group13.game;

import com.badlogic.gdx.graphics.g2d.Sprite;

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
}
