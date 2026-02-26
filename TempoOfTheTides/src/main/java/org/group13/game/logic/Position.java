package org.group13.game.logic;

import org.group13.game.logic.tiles.Tile;

/**
 * Represents the position of an object in space, both as a screen coordinate and as a {@link Tile} index.
 */
public class Position {
    private double x;
    private double y;

    /**
     * Get the x value of the position as a screen coordinate.
     *
     * @return the raw value of the x parameter
     */
    public double getCoordX() {
        return this.x;
    }

    /**
     * Get the y value of the position as a screen coordinate.
     *
     * @return the raw value of the y parameter
     */
    public double getCoordY() {
        return this.y;
    }

    /**
     * Get the x {@link Tile} coordinate (index) of the position.
     *
     * @return an int representing the x {@link Tile} coordinate of the position
     */
    public int getTileX() {
        return (int) this.x; // TODO: Properly convert to tile x index
    }

    /**
     * Get the y {@link Tile} coordinate (index) of the position.
     *
     * @return an int representing the y {@link Tile} coordinate of the position
     */
    public int getTileY() {
        return (int) this.y; // TODO: Properly convert to tile y index
    }
}
