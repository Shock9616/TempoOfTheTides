package org.group13.game.logic;

import org.group13.game.logic.tiles.Tile;

/**
 * Represents the position of an object in space, both as a screen coordinate and as a {@link Tile} index.
 */
public class Position {
    private double x;
    private double y;

    /**
     * Construct a new position at the origin
     */
    public Position() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Construct a new position with the given screen coordinates
     *
     * @param x the x screen coordinate
     * @param y the y screen coordinate
     */
    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Construct a new position with the given tile coordinates
     *
     * <p>Scales the provided coordinates to convert from tile coordinates to screen coordinates</p>
     *
     * @param x the x tile coordinate
     * @param y the y tile coordinate
     */
    public Position(int x, int y) {
        // TODO: Scale coordinates based on tile size
        this.x = x * 64;
        this.y = y * 64;
    }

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
        return (int) this.x / 64; // TODO: Account for tiles not starting at actual (0,0)
    }

    /**
     * Get the y {@link Tile} coordinate (index) of the position.
     *
     * @return an int representing the y {@link Tile} coordinate of the position
     */
    public int getTileY() {
        return (int) this.y / 64; // TODO: Account for tiles not starting at actual (0,0)
    }
}
