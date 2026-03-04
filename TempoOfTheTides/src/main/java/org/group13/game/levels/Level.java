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

/** Base class for all levels. */
public abstract class Level {

    protected int score;

    protected final int width;
    protected final int height;

    protected Tile[][] grid;
    protected final List<Entity> entities;

    protected MusicHandler musicHandler;

    protected StartTile startTile;
    protected EndTile endTile;

    /** Create a level with the given grid dimensions. */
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
    }

    /** Fill the grid with default tiles. */
    private void initGrid() {
        grid = new Tile[width][height];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Tile(new Position(x, y));
            }
        }
    }

    /** Define the level layout (including start/end tiles). */
    protected abstract void buildLayout();

    /** Return current score. */
    public int getScore() {
        return score;
    }

    /** Return all entities in the level. */
    public Entity[] getEntities() {
        return entities.toArray(new Entity[0]);
    }

    /** Return all tiles as a flat array. */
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

    /** Get a tile by grid coordinates. */
    protected Tile getTileAt(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return null;
        }
        return grid[x][y];
    }

    /** Replace a tile in the grid. */
    protected void setTileAt(int x, int y, Tile tile) {
        grid[x][y] = tile;
    }

    /** Set the start tile at the given coordinates. */
    protected void setStartTile(int x, int y) {
        StartTile t = new StartTile(new Position(x, y));
        setTileAt(x, y, t);
        startTile = t;
    }

    /** Set the end tile at the given coordinates. */
    protected void setEndTile(int x, int y) {
        EndTile t = new EndTile(new Position(x, y));
        setTileAt(x, y, t);
        endTile = t;
    }

    /** Spawn the player onto the start tile. */
    protected void spawnPlayer() {
        if (startTile == null) {
            // TODO: ensure buildLayout() calls setStartTile(...)
            throw new IllegalStateException("StartTile not set.");
        }

        Player player = new Player();
        startTile.addEntity(player);
        entities.add(player);

        // TODO: when Entity exposes setPosition/getPosition, sync player position to start tile
    }

    protected void spawnEnemies() {
        // TODO
    }

    protected void spawnRewards() {
        // TODO
    }

    protected void spawnTraps() {
        // TODO
    }

    protected void win() {
        // TODO
    }
}