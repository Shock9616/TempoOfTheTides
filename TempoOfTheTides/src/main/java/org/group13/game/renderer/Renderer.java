package org.group13.game.renderer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.rewards.BonusReward;
import org.group13.game.logic.entities.rewards.RegularReward;
import org.group13.game.logic.tiles.EndTile;
import org.group13.game.logic.tiles.StartTile;
import org.group13.game.logic.tiles.Tile;
//import org.group13.game.menu.Menu;
import org.group13.game.levels.Menu;

import java.util.ArrayList;

/**
 * Responsible for rendering all visual game entities to screen.
 *
 * <p>Handles all camera positioning. All coordinates drawn using
 * world units.
 * </p>
 *
 */
public class Renderer {
    private final float marginLeftRight = 1f;
    private final float marginTop = 2f;
    private final OrthographicCamera camera;
    private final FitViewport viewport;
    private final SpriteBatch batch;
    private Level currentLevel;
    private int currentLevelNum;
    private float worldWidth;
    private float worldHeight;

    private float drawTimer;
    private float drawDuration;
    private boolean offBeat;
    private boolean drawBox;
    private float boxThickness;

    private Texture background;
    private Sprite spriteBackground;

    private BitmapFont font;
    private ShapeRenderer shapeRenderer;


    /**
     * Constructs a new Renderer with specified world dimensions.
     *
     * <p>Camera is initialized and positioned at center of world</p>
     *
     * @param worldWidth  The width of the game in world units.
     * @param worldHeight The height of the game in world units.
     *
     */
    public Renderer(float worldWidth, float worldHeight) {
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;

        drawTimer = 0f;
        drawDuration = 0.5f;
        offBeat = false;
        drawBox = false;
        boxThickness = 0.5f; // in world units

        camera = new OrthographicCamera();
        camera.setToOrtho(true, worldWidth, worldHeight);
        viewport = new FitViewport(worldWidth, worldHeight, camera);
        viewport.apply();

        camera.position.set(worldWidth / 2f, worldHeight / 2f, 0);
        camera.update();

        batch = new SpriteBatch();

        background = new Texture("textures/background.png");
        spriteBackground = new Sprite(background);

        font = new BitmapFont(); // Use default font for now
        font.setUseIntegerPositions(false);
        font.getData().setScale(0.05f, -0.05f); // Flip vertically

        shapeRenderer = new ShapeRenderer();

    }

    /**
     * Renders a single frame of the game world
     *
     * <p> method should be called once per frame by game loop.
     * Clears the screen, updates camera projection matrix,
     * renders all drawables in level.</p>
     *
     * @param level The current Level to be rendered
     *
     */
    public void renderFrame(Level level) {
        if (currentLevel != level) {
            currentLevel = level;
            setLevelParameters(level);
        }

        clearScreen();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        if(currentLevel instanceof Menu){
            drawMenu();
        } else {
            drawBackground();
            drawTiles(level);
            drawEntities(level);
            drawHUD(level);
        }

        batch.end();
    }

    /**
     * Called once at the start of every level change.
     *
     * <p></p>Used when new level is loaded in order to recalculate total map size
     * and updates camera position </p>
     *
     * @param level contains a reference to level used to find level's settings
     *
     */
    public void setLevelParameters(Level level) {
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
     *
     */
    private void clearScreen() {
        ScreenUtils.clear(Color.BLACK);
    }

    /**
     * draws background of game world without overlapping with playable area,
     * allowing for more optimized performance.
     *
     *
     */
    private void drawBackground() {
        for (int x = 0; x < worldWidth; x++) {
            // Top edge
            spriteBackground.setSize(1, 1);
            spriteBackground.setPosition(x, 0);
            spriteBackground.draw(batch);

            spriteBackground.setPosition(x, 1);
            spriteBackground.draw(batch);

            // Bottom edge
            spriteBackground.setPosition(x, worldHeight - 2);
            spriteBackground.draw(batch);

            spriteBackground.setPosition(x, worldHeight - 1);
            spriteBackground.draw(batch);
        }

        for (int y = 2; y < worldHeight - 2; y++) {
            spriteBackground.setSize(1, 1);

            // Left edge
            spriteBackground.setPosition(0, y);
            spriteBackground.draw(batch);

            // Right edge
            spriteBackground.setPosition(worldWidth - 1, y);
            spriteBackground.draw(batch);
        }
    }

    /**
     * Renders all Tile objects within the level
     *
     * @param level contains tile data to be rendered
     *
     */
    private void drawTiles(Level level) {
        Position pos;
        Sprite sprite;

        float x;
        float y;
        Tile[] tiles = level.getTiles();

        for (Tile tile : tiles) {
            pos = tile.getPosition();
            x = pos.getX();
            y = pos.getY();
            sprite = tile.getSprite();
            sprite.setSize(1, 1);
            sprite.setPosition(x + marginLeftRight, y + marginTop);
            sprite.draw(batch);
        }
    }

    /**
     * Renders all Entity objects within the level
     *
     * @param level contains tile data to be rendered
     *
     */
    private void drawEntities(Level level) {
        Position pos;
        Sprite sprite;

        float x;
        float y;
        Entity[] entities = level.getEntities();

        for (Entity entity : entities) {
            pos = entity.getPosition();
            x = pos.getX();
            y = pos.getY();
            sprite = entity.getSprite();
            sprite.setSize(1, 1);
            sprite.setPosition(x + marginLeftRight, y + marginTop);
            sprite.draw(batch);
        }
    }

    /**
     * Draws all HUD elements
     *
     * @param level passes a {@link Level} class object
     * */
    private void drawHUD(Level level) {
        int score = level.getScore();
        String scoreText = "Score: " + score;

        font.draw(batch, scoreText, camera.position.x - worldWidth / 2, camera.position.y - worldHeight / 2);

        checkOffBeat();
    }


    /**
     * Check if the player is off beat, ie tripped
     *
     * <p>If player is off beat, draw red rectangles around border for
     * {@link this.drawDuration} before disappearing</p>
     * */
    private void checkOffBeat(){
        //get if player tripped
        if(offBeat){
            drawBox = true;
            drawTimer = drawDuration;
            offBeat = false;
        }

        if(drawBox){
            drawTimer -= Gdx.graphics.getDeltaTime();
            if(drawTimer <= 0){
                drawBox = false;
            } else {
                drawBox();
            }
        }
    }

    /**
     * Draws rectangular outlines around border
     * */
    private void drawBox(){
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(1, 0, 0, 1);
        //left
        shapeRenderer.rect(0, 0, boxThickness, worldHeight);

        //right
        shapeRenderer.rect(worldWidth - 0.5f, 0, boxThickness, worldHeight);

        //top
        shapeRenderer.rect(boxThickness, 0, worldWidth - boxThickness, boxThickness);

        //bottom
        shapeRenderer.rect(boxThickness, worldHeight - boxThickness, worldWidth - boxThickness, boxThickness);


        shapeRenderer.end();
    }

    /**
     * sets {@link this.offBeat} to new state
     *
     * @param state new state to change to
     * */
    public void setOffBeat(boolean state){
        this.offBeat = state;
    }

    /**
     * draws all menu items
     * */
    private void drawMenu(){
        Menu menu = (Menu) currentLevel;
        ArrayList<Sprite> sprites = menu.getSprites();

        //TODO: optimize draw algorithm
        for(int x = 0; x < worldWidth; x++){
            for(int y = 0; y < worldHeight; y++){
                spriteBackground.setSize(1, 1);
                spriteBackground.setPosition(x, y);
                spriteBackground.draw(batch);
            }
        }

        //draw all sprites assuming size/pos have been set
        for(Sprite s : sprites){
            s.draw(batch);
        }


    }

    /**
     * Resizes the viewport
     *
     * <p>Should be called whenever window is resized</p>
     *
     * @param width  the new screen width in pixels
     * @param height the new screen height in pixels
     *
     */
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    /**
     * Disposes of all GPU resources used by Renderer
     *
     * <p>Should be called when Renderer is no longer needed</p>
     *
     */
    public void dispose() {
        batch.dispose();
        background.dispose();
    }

    /**
     * returns camera object
     * */
    public Camera getCamera() {
        return camera;
    }
}

