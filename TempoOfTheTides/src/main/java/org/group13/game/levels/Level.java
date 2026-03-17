package org.group13.game.levels;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.music.MusicHandler;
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
 *
 * <p>A level manages the tile grid, entities placed on the board,
 * and the start/end tiles for the player.</p>
 */
public abstract class Level {

    /** The globally accessible current level instance. */
    protected static Level instance;

    /** Current score for the level. */
    protected int score;

    /** Indicates whether the player has completed the level. */
    protected boolean won = false;

    /** Indicates whether the player has lost the level. */
    protected boolean lost = false;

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

    /** Top-left position of the playable area within the level grid. */
    protected Position playableAreaStart;

    /** Bottom-right position of the playable area within the level grid. */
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
        this.score = 0;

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

    /** Initializes the tile grid with default tiles. */
    private void initGrid() {
        grid = new Tile[width][height];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Tile(new Position(x, y), new Sprite());
            }
        }
    }

    /**
     * Defines the layout of the level.
     *
     * <p>Implementations should set start/end tiles and place entities.</p>
     */
    protected abstract void buildLayout();

    /**
     * Returns the current score.
     *
     * @return level score
     */
    public int getScore() {
        return score;
    }

    /** @param score the new score */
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
        if (score < 0) score = 0;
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
        return won;
    }

    /**
     * Returns whether the player has lost the level.
     *
     * @return true if the player has lost the level
     */
    public boolean isLost() {
        return lost;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Entity[] getEntities() {
        return entities.toArray(new Entity[0]);
    }

    /** remove a specific entity*/
    public void removeEntity(Entity entity) {
        entity.currentTile().removeEntity(entity);
        entities.remove(entity);
    }

    /** @return all tiles in the level as a flat array */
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

    public Tile getTileAt(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return null;
        }
        return grid[x][y];
    }

    protected void setTileAt(int x, int y, Tile tile) {
        grid[x][y] = tile;
    }

    protected void setStartTile(int x, int y) {
        StartTile t = new StartTile(new Position(x, y), new Sprite());
        setTileAt(x, y, t);
        startTile = t;
    }

    protected void setEndTile(int x, int y) {
        EndTile t = new EndTile(new Position(x, y), new Sprite());
        setTileAt(x, y, t);
        endTile = t;
    }

    protected void setPlayableArea(int startX, int startY, int endX, int endY) {
        playableAreaStart = new Position(startX, startY);
        playableAreaEnd = new Position(endX, endY);
    }

    public Position getPlayableAreaStart() {
        return playableAreaStart;
    }

    public Position getPlayableAreaEnd() {
        return playableAreaEnd;
    }

    public Tile getPlayableAreaStartTile() {
        if (playableAreaStart == null) return null;
        return getTileAt(playableAreaStart.getX(), playableAreaStart.getY());
    }

    public Tile getPlayableAreaEndTile() {
        if (playableAreaEnd == null) return null;
        return getTileAt(playableAreaEnd.getX(), playableAreaEnd.getY());
    }

    protected void placeEntity(Entity entity, int x, int y) {
        Tile tile = getTileAt(x, y);
        if (tile == null) return;

        tile.addEntity(entity);
        entities.add(entity);
    }

    protected void spawnPlayer() {
        if (startTile == null) {
            throw new IllegalStateException("StartTile not set.");
        }

        Player player = new Player(new Sprite(), startTile.getPosition(), this, new InputHandler());
        startTile.addEntity(player);
        entities.add(player);
    }

    protected void spawnEnemies() {}
    protected void spawnRewards() {}
    protected void spawnTraps() {}
    protected void spawnBarriers() {}

    public void win() {
        won = true;
        System.out.println("Level complete!");
    }

    public void lose() {
        lost = true;
        System.out.println("Game Over!");
    }

    public int getTraceDistance() {
        int smallerSide = Math.min(width, height);
        int d = (int) Math.ceil(smallerSide / 2.5);

        if (d < 3) d = 3;
        if (d > 8) d = 8;

        return d;
    }

    public int getDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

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
}