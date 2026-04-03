package org.group13.game.levels;

import java.util.ArrayList;
import java.util.List;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.rewards.RegularReward;
import org.group13.game.logic.tiles.EndTile;
import org.group13.game.logic.tiles.StartTile;
import org.group13.game.logic.tiles.Tile;
import org.group13.game.music.MusicHandler;

/**
 * Base class for all levels in the game.
 *
 * <p>A level manages the tile grid, entities placed on the board,
 * and the start/end tiles for the player.</p>
 */
public abstract class Level {
    /**
     * The globally accessible current level instance.
     */
    protected static Level instance;

    private static final double TRACE_DISTANCE_DIVISOR = 2.5;
    private static final int MIN_TRACE_DISTANCE = 3;
    private static final int MAX_TRACE_DISTANCE = 8;
    private static final int INITIAL_SCORE = 5;

    /**
     * Width of the level in tiles.
     */
    protected final int width;
    /**
     * Height of the level in tiles.
     */
    protected final int height;
    /**
     * List of all entities currently in the level.
     */
    protected final List<Entity> entities;
    /**
     * Current score for the level.
     */
    protected int score;
    /**
     * Indicates whether the player has completed the level.
     */
    protected boolean won = false;
    /**
     * Indicates whether the player has lost the level.
     */
    protected boolean lost = false;
    /**
     * 2D grid representing the tiles in the level.
     */
    protected Tile[][] grid;
    /**
     * Music handler used by the level.
     */
    protected MusicHandler musicHandler;

    /**
     * Tile where the player begins.
     */
    protected StartTile startTile;

    /**
     * Tile that represents the level exit.
     */
    protected EndTile endTile;

    /**
     * Top-left position of the playable area within the level grid.
     */
    protected Position playableAreaStart;

    /**
     * Bottom-right position of the playable area within the level grid.
     */
    protected Position playableAreaEnd;

    /**
     * Constructs a new level with the specified dimensions.
     *
     * @param width  number of tiles horizontally
     * @param height number of tiles vertically
     */
    protected Level(int width, int height) {
        this.width = width;
        this.height = height;
        this.entities = new ArrayList<>();

        // Initialize score for the level
        this.score = INITIAL_SCORE;

        initGrid();
        buildLayout();
        spawnTraps();
        spawnBarriers();
        spawnRewards();
        spawnPlayer();
        spawnEnemies();
    }

    /**
     * Returns the current level instance.
     *
     * @return the current level, or {@code null} if none has been created yet
     */
    public static Level getCurrentLevel() {
        return instance;
    }

    /**
     * Changes the current level to the provided level.
     *
     * @param level the new current level
     */
    protected static void changeLevel(Level level) {
        instance = level;
    }

    /**
     * Initializes the tile grid with default tiles.
     */
    private void initGrid() {
        grid = new Tile[width][height];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Tile(new Position(x, y));
            }
        }
    }

    /**
     * Defines the layout of the level.
     *
     * <p>Implementations should set start/end tiles and place entities.</p>
     */
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(0, 0);
        setEndTile(width - 1, height - 1);
    }

    /**
     * Returns the current score.
     *
     * @return level score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score for the level.
     *
     * @param score the new score
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Adds the specified amount to the score.
     *
     * <p>Ensures score does not go below zero.</p>
     *
     * @param amount value to add (can be negative)
     */
    public void addScore(int amount) {
        score += amount;
        if (score < 0)
            score = 0;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        score = 0;
    }

    /**
     * Returns whether the player has completed the level.
     *
     * @return true if the player has won the level
     */
    public boolean isWon() {
        return playerOnEndTile() && allKeysCollected();
    }

    /**
     * Returns whether the player has lost the level.
     *
     * @return true if the player has lost the level
     */
    public boolean isLost() {
        return lost;
    }

    /**
     * Returns the width of the level in tiles.
     *
     * @return level width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Returns the height of the level in tiles.
     *
     * @return level height
     */
    public int getHeight() {
        return height;
    }

    /**
     * Returns all entities currently in the level.
     *
     * @return array of entities in the level
     */
    public Entity[] getEntities() {
        return entities.toArray(new Entity[0]);
    }

    /**
     * Removes a specific entity from the level.
     *
     * <p>The entity is removed from both its current tile and the
     * internal entity list.</p>
     *
     * @param entity the entity to remove
     */
    public void removeEntity(Entity entity) {
        entity.currentTile().removeEntity(entity);
        entities.remove(entity);
    }

    /**
     * Returns all tiles in the level as a flat array.
     *
     * @return array of all tiles in row-major order
     */
    public Tile[] getTiles() {
        Tile[] flat = new Tile[width * height];
        int i = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                flat[i++] = grid[x][y];
            }
        }

        return flat;
    }

    /**
     * Returns the tile at the specified grid coordinates.
     *
     * @param x tile x coordinate
     * @param y tile y coordinate
     * @return the tile, or null if out of bounds
     */
    public Tile getTileAt(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return null;
        }
        return grid[x][y];
    }

    /**
     * Replaces the tile at the specified coordinates.
     *
     * @param x    tile x coordinate
     * @param y    tile y coordinate
     * @param tile tile to place
     */
    protected void setTileAt(int x, int y, Tile tile) {
        grid[x][y] = tile;
    }

    /**
     * Sets the start tile for the level.
     *
     * @param x tile x coordinate
     * @param y tile y coordinate
     */
    protected void setStartTile(int x, int y) {
        StartTile t = new StartTile(new Position(x, y));
        setTileAt(x, y, t);
        startTile = t;
    }

    /**
     * Sets the end tile for the level.
     *
     * @param x tile x coordinate
     * @param y tile y coordinate
     */
    protected void setEndTile(int x, int y) {
        EndTile t = new EndTile(new Position(x, y));
        setTileAt(x, y, t);
        endTile = t;
    }

    /**
     * Sets the rectangular playable area for this level.
     *
     * <p>The playable area is defined by its top-left and bottom-right tile
     * coordinates, inclusive.</p>
     *
     * @param startX x-coordinate of the top-left playable tile
     * @param startY y-coordinate of the top-left playable tile
     * @param endX   x-coordinate of the bottom-right playable tile
     * @param endY   y-coordinate of the bottom-right playable tile
     */
    protected void setPlayableArea(int startX, int startY, int endX, int endY) {
        playableAreaStart = new Position(startX, startY);
        playableAreaEnd = new Position(endX, endY);
    }

    /**
     * Returns the top-left position of the playable area.
     *
     * @return the top-left playable position, or {@code null} if not set
     */
    public Position getPlayableAreaStart() {
        return playableAreaStart;
    }

    /**
     * Returns the bottom-right position of the playable area.
     *
     * @return the bottom-right playable position, or {@code null} if not set
     */
    public Position getPlayableAreaEnd() {
        return playableAreaEnd;
    }

    /**
     * Returns the top-left tile of the playable area.
     *
     * @return the starting playable tile, or {@code null} if the playable area
     * has not been set
     */
    public Tile getPlayableAreaStartTile() {
        if (playableAreaStart == null)
            return null;
        return getTileAt(playableAreaStart.getX(), playableAreaStart.getY());
    }

    /**
     * Returns the bottom-right tile of the playable area.
     *
     * @return the ending playable tile, or {@code null} if the playable area
     * has not been set
     */
    public Tile getPlayableAreaEndTile() {
        if (playableAreaEnd == null)
            return null;
        return getTileAt(playableAreaEnd.getX(), playableAreaEnd.getY());
    }

    /**
     * Places an entity onto a tile and registers it in the level.
     *
     * @param entity entity to place
     * @param x      tile x coordinate
     * @param y      tile y coordinate
     */
    protected void placeEntity(Entity entity, int x, int y) {
        Tile tile = getTileAt(x, y);
        if (tile == null)
            return;

        tile.addEntity(entity);
        entities.add(entity);
    }

    /**
     * Spawns the player on the start tile.
     */
    protected void spawnPlayer() {
        if (startTile == null) {
            throw new IllegalStateException("StartTile not set.");
        }

        Player player =
            new Player(new Position(startTile.getPosition().getX(), startTile.getPosition().getY()),
                       this, new InputHandler());
        startTile.addEntity(player);
        entities.add(player);
    }

    /**
     * Spawns enemies for the level. Subclasses should override.
     */
    protected void spawnEnemies() {
    }

    /**
     * Spawns rewards for the level. Subclasses should override.
     */
    protected void spawnRewards() {
    }

    /**
     * Spawns traps for the level. Subclasses should override.
     */
    protected void spawnTraps() {
    }

    /**
     * Spawns barriers for the level. Subclasses should override.
     */
    protected void spawnBarriers() {
    }

    /**
     * Called when the player completes the level.
     */
    public void win() {
        won = true;
        System.out.println("Level complete!");
    }

    /**
     * Called when the player loses the level.
     */
    public void lose() {
        lost = true;
    }

    /**
     * Returns the tracing radius (in tiles).
     *
     * <p>Enemies should start tracing when distance(player, enemy) <= this value.</p>
     *
     * <p>Scaled by map size so different levels feel consistent.</p>
     *
     * @return trace distance in tiles
     */
    public int getTraceDistance() {
        int smallerSide = Math.min(width, height);
        int d = (int)Math.ceil(smallerSide / TRACE_DISTANCE_DIVISOR);

        if (d < MIN_TRACE_DISTANCE)
            d = MIN_TRACE_DISTANCE;
        if (d > MAX_TRACE_DISTANCE)
            d = MAX_TRACE_DISTANCE;

        return d;
    }

    /**
     * Returns the Manhattan distance between two tile coordinates.
     *
     * @param x1 tile x of first point
     * @param y1 tile y of first point
     * @param x2 tile x of second point
     * @param y2 tile y of second point
     * @return Manhattan distance in tiles
     */
    public int getDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    /**
     * Returns the Manhattan distance between two Positions using their tile coordinates.
     *
     * @param a first position
     * @param b second position
     * @return Manhattan distance in tiles
     */
    public int getDistance(Position a, Position b) {
        return getDistance(a.getX(), a.getY(), b.getX(), b.getY());
    }

    /**
     * Returns a reference to the level's {@link MusicHandler}
     *
     * @return the level's {@link MusicHandler}
     */
    public MusicHandler getMusicHandler() {
        return this.musicHandler;
    }

    /**
     * Check if the player is currently standing on the end tile
     *
     * @return true if the player is on the end tile, otherwise false
     */
    private boolean playerOnEndTile() {
        for (Entity e : this.endTile.getEntities()) {
            if (e instanceof Player) {
                return true;
            }
        }

        return false;
    }

    /**
     * Check if all keys (regular rewards) have been collected
     *
     * @return true if all keys are collected, otherwise false
     */
    private boolean allKeysCollected() {
        for (Entity e : this.entities) {
            if (e instanceof RegularReward) {
                return false;
            }
        }

        return true;
    }
}
