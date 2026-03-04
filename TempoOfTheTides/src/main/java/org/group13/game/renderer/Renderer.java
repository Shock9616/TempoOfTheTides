package org.group13.game.renderer;

import com.badlogic.gdx.graphics.OrthographicCamera;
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

    /**
     * Constructs a new Renderer with specified world dimensions.
     *
     * <p>Camera is initialized and positioned at center of world</p>
     *
     * @param worldWidth The width of the game in world units.
     * @param worldHeight The height of the game in world units.
     * */
    public Renderer(float worldWidth, float worldHeight){
        camera = new OrthographicCamera();
        viewport = new FitViewport(worldWidth, worldHeight, camera);
        batch = new SpriteBatch();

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
     * */
    private void drawBackground(){
        //TODO: draw background art (texture)
    }

    /**
     * Renders all Tile objects within the level
     *
     * @param level contains tile data to be rendered
     * */
    private void drawTiles(Level level){
        //TODO: draw all sprites of tiles
        for (Tile tile : level.tiles){
            tile.getSprite().draw(batch);
        }
    }
    /**
     * Renders all Entity objects within the level
     *
     * @param level contains tile data to be rendered
     * */
    private void drawEntities(Level level){
        //TODO: draw all sprites of entities
        for (Entity entity : level.entities) {
            entity.getSprite().draw(batch);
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
    }

}
