package org.group13.game.renderer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.graphics.Color;

import org.group13.game.Drawable;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.tiles.Tile;

/**
 * Responsible for rendering all visual game entities to screen.
 *
 * <p>Handles all camera positioning. All coordinates drawn using
 * world units.
 * </p>
 * */
public class Renderer {
    private final float marginLeftRight = 1f;
    private final float marginTop = 2f;

    private Level currentLevel;

    private final OrthographicCamera camera;
    private final FitViewport viewport;
    private final SpriteBatch batch;
    private float worldWidth;
    private float worldHeight;

    private Texture backgroundTile;
    private Sprite backgroundSprite;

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

        //margin = 1f;

        camera = new OrthographicCamera();
        camera.setToOrtho(true, worldWidth, worldHeight);
        viewport = new FitViewport(worldWidth, worldHeight, camera);
        viewport.apply();

        camera.position.set(worldWidth / 2f, worldHeight / 2f, 0);
        camera.update();

        batch = new SpriteBatch();
        backgroundTile = new Texture("textures/background.png");
        backgroundSprite = new Sprite(backgroundTile);
    }
    //testing method, will delete once drawTiles() and drawEntities() are working
    public void test(SpriteBatch batch){
        //clearScreen(); //test1
        //viewport.apply();
        //batch.setProjectionMatrix(viewport.getCamera().combined);
        //batch.setProjectionMatrix(camera.combined);
        //camera.update();
        //batch.setProjectionMatrix(camera.combined);

        //batch.draw(backgroundTile, 0*64, 1*64); //test1

        Texture tile = new Texture("textures/tile.png");
        Sprite[] tiles = new Sprite[4];

        tiles[0] = createTile(tile, 0, 0);
        tiles[1] = createTile(tile, 1, 0);
        tiles[2] = createTile(tile, 2, 0);
        tiles[3] = createTile(tile, 3, 0);
        //Tile[] tiles = level.getTiles();
        //System.out.println("drawing");
        //Sprite T = createTile(tile, 10, 10);

        for (Sprite t : tiles){
            //sprite = tile.getSprite();
            t.draw(batch);
        }

    }
    public void drawSingle(float x, float y){
        backgroundSprite.setSize(1,1);
        backgroundSprite.setPosition(x, y);
        backgroundSprite.draw(batch);
        System.out.println("---- Drawing sprite at: (" + x + ", " + y + ")");

    }

    //debug helper method
    private Sprite createTile(Texture tileTexture, float x, float y){
        int tileWidth = 1;
        int tileHeight = 1;

        Sprite sprite = new Sprite(tileTexture);
        sprite.setSize(tileWidth,tileHeight);
        sprite.setPosition(x,y);

        return sprite;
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
        if(currentLevel != level){
            currentLevel = level;
            setLevelParameters(level);
        }

        clearScreen();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        //Debug single draws
        //System.out.println();
        //drawSingle(0,0);
        //drawSingle(14,9);
        //drawSingle(1.5f,2f);
        //drawSingle(11,11);

        drawBackground();
        //test(batch); //draws tiles
        //drawTiles(level);
        //drawEntities(level);

        batch.end();
    }
    /**
     * Called once at the start of every level change.
     *
     * <p></p>Used when new level is loaded in order to recalculate total map size
     * and updates camera position </p>
     *
     * @param level contains a reference to level used to find level's settings
     *  */
    public void setLevelParameters(Level level){
        float playableWidth = level.getWidth();
        float playableHeight = level.getHeight();

        worldWidth = playableWidth + marginLeftRight * 2f;
        worldHeight = playableHeight + marginTop * 2f;

        camera.viewportWidth = worldWidth;
        camera.viewportHeight = worldHeight;
        camera.position.set(playableWidth / 2f, playableHeight / 2f, 0);
        camera.update();

        viewport.setWorldSize(worldWidth, worldHeight);
        viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        //viewport.apply();
    }

    /**
     * Clears the screen
     * */
    private void clearScreen(){
        ScreenUtils.clear(Color.BLACK);
    }

    /**
     * draws background of game world without overlapping with playable area,
     * allowing for more optimized performance.
     *
     * */
    private void drawBackground(){
        for(int x = 0; x < worldWidth; x++){
            for(int y = 0; y < worldHeight; y++){
                if(x == 0 || x == worldWidth-1 || y == 0 || y == 1 ||
                        y == worldHeight-1 || y == worldHeight - 2){
                    backgroundSprite.setSize(1,1);
                    backgroundSprite.setPosition(x, y);
                    backgroundSprite.draw(batch);
                }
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
        Position pos;
        float x;
        float y;
        Tile[] tiles = level.getTiles();

        for (Tile tile : tiles){
            pos = tile.getPosition();
            x = pos.getX();
            y = pos.getY();

            sprite = tile.getSprite();
            sprite.setPosition(x + marginLeftRight, y + marginTop);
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
        Position pos;
        float x;
        float y;
        Entity[] entities = level.getEntities();

        for (Entity entity : entities){
            pos = entity.getPosition();
            x = pos.getX();
            y = pos.getY();

            sprite = entity.getSprite();
            sprite.setPosition(x + marginLeftRight, y + marginTop);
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
        viewport.update(width, height, true);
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
