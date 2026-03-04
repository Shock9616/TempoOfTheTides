package org.group13.game.levels;

import org.group13.game.logic.MusicHandler;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.tiles.EndTile;
import org.group13.game.logic.tiles.StartTile;
import org.group13.game.logic.tiles.Tile;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all levels in the game.
 * <p>
 * A level manages the tile grid, entities placed on the board,
 * and the start/end tiles for the player.
 */
public abstract class Level {

    /** Current score for the level. */
    protected int score;

    /** Width of the level in tiles. */
    protected final int width;

    /** Height of the level in tiles. */
    protected final int height;

    /** 2D grid representing the tiles in the level. */
    protected Tile[][] grid;

    /** List of all entities currently in the level. */
    protected final List<Entity> entities;

    /** Music handler used by the level. */
    protected MusicHandler musicHandler;

    /** Tile where the player begins. */
    protected StartTile startTile;

    /** Tile that represents the level exit. */
    protected EndTile endTile;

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

        initGrid();
        buildLayout();
        spawnPlayer();
        spawnEnemies();
        spawnRewards();
        spawnTraps();
        spawnBarriers();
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
     * Implementations should set start/end tiles and place entities.
     */
    protected abstract void buildLayout();

    /**
     * Returns the current score of the level.
     *
     * @return the score
     */
    public int getScore() {
        return score;
    }

    /**
     * Returns all entities currently in the level.
     *
     * @return array of entities
     */
    public Entity[] getEntities() {
        return entities.toArray(new Entity[0]);
    }

    /**
     * Returns all tiles in the level as a flat array.
     *
     * @return array of tiles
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
    protected Tile getTileAt(int x, int y) {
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
     * Places an entity onto a tile and registers it in the level.
     *
     * @param entity entity to place
     * @param x      tile x coordinate
     * @param y      tile y coordinate
     */
    protected void placeEntity(Entity entity, int x, int y) {
        Tile tile = getTileAt(x, y);
        if (tile == null) {
            return;
        }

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

        Player player = new Player();
        startTile.addEntity(player);
        entities.add(player);
    }

    /**
     * Spawns enemies for the level.
     * Subclasses should override this method.
     */
    protected void spawnEnemies() {}

    /**
     * Spawns rewards for the level.
     * Subclasses should override this method.
     */
    protected void spawnRewards() {}

    /**
     * Spawns traps for the level.
     * Subclasses should override this method.
     */
    protected void spawnTraps() {}

    /**
     * Spawns barriers for the level.
     * Subclasses should override this method.
     */
    protected void spawnBarriers() {}

    /**
     * Called when the player completes the level.
     */
    protected void win() {
        System.out.println("Level complete!");
    }
}