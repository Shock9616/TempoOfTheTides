package org.group13.game.logic;

import org.group13.game.levels.Level;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.tiles.Tile;

/**
 * Represents the coordinates of an {@link Entity} or {@link Tile}.
 *
 * <p>These coordinates are used to refer to {@link Tile}s in the current {@link Level}'s {@link Tile} array, and
 * subsequently the {@linkplain Entity Entities} on those tiles</p>
 */
public class Position {
    private int x;
    private int y;

    /**
     * Construct a new position at the origin.
     */
    public Position() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Construct a new position with the given coordinates.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Get the x coordinate of the position.
     *
     * @return an int for the x coordinate of the position
     */
    public int getX() {
        return this.x;
    }

    /**
     * Set a new x coordinate for this position.
     *
     * @param x the new x coordinate to use
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Get the y coordinate of the position.
     *
     * @return an int for the y coordinate of the position
     */
    public int getY() {
        return this.y;
    }

    /**
     * Set a new y coordinate for this position.
     *
     * @param y the new y coordinate to use
     */
    public void setY(int y) {
        this.y = y;
    }
}
