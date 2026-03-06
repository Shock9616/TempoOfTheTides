package org.group13.game.renderer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.Color;

import org.group13.game.levels.Level;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.tiles.Tile;

/**
 * Responsible for rendering all visual game entities to screen.
 * */

public class Renderer {
    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final SpriteBatch batch;
    private float worldWidth;
    private float worldHeight;

    private Texture backgroundTile;

    /**
     * Constructs a new Renderer with specified world dimensions.
     *
     * <p>Camera is initialized and positioned at center of world</p>
     *
     * @param worldWidth The width of the game in world units.
     * @param worldHeight The height of the game in world units.
     * */
    public Renderer(float worldWidth, float worldHeight){
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        camera = new OrthographicCamera();
        viewport = new FitViewport(worldWidth, worldHeight, camera);
        batch = new SpriteBatch();

        //TODO: add real pathing to background
        backgroundTile = new Texture(Gdx.files.internal("background tile location"));

        camera.position.set(worldWidth / 2f, worldHeight / 2f, 0);
        camera.update();
    }

    /**
     * Renders a single frame of the game world
     *
     * <p> method should be called once per frame by game loop.
     * Clears the screen, updates camera projection matrix,
     * renders all drawables in level.</p>
     *
     * @param level The current Level to be rendered
     * */
    public void renderFrame(Level level){
        clearScreen();

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        drawBackground(batch);
        drawTiles(level);
        drawEntities(level);

        batch.end();
    }

    /**
     * Clears the screen
     * */
    private void clearScreen(){
        ScreenUtils.clear(Color.BLACK);
    }

    /**
     * draws background of game world.
     *
     * @param batch contains the SpriteBatch used to draw all textures and sprites
     * */
    private void drawBackground(SpriteBatch batch){
            for(int x = 0; x < worldWidth; x++){
                for(int y = 0; y < worldHeight; y++){
                    batch.draw(backgroundTile, x, y, 1, 1);
                }
            }
    }

    /**
     * Renders all Tile objects within the level
     *
     * @param level contains tile data to be rendered
     * */
    private void drawTiles(Level level){
        //TODO: draw all sprites of tiles
        Sprite sprite;
        Tile[] tiles = level.getTiles();

        for (Tile tile : tiles){
            sprite = tile.getSprite();
            sprite.draw(batch);
        }
    }
    /**
     * Renders all Entity objects within the level
     *
     * @param level contains tile data to be rendered
     * */
    private void drawEntities(Level level){
        //TODO: draw all sprites of entities
        Sprite sprite;
        Entity[] entities = level.getEntities();

        for (Entity entity : entities) {
            sprite = entity.getSprite();
            sprite.draw(batch);
        }
    }
    /**
     * Resizes the viewport
     *
     * <p>Should be called whenever window is resized</p>
     *
     * @param width the new screen width in pixels
     * @param height the new screen height in pixels
     * */
    public void resize(int width, int height){
        viewport.update(width, height);
    }

    /**
     * Disposes of all GPU resources used by Renderer
     *
     * <p>Should be called when Renderer is no longer needed</p>
     * */
    public void dispose(){
        batch.dispose();
        backgroundTile.dispose();
    }
}
