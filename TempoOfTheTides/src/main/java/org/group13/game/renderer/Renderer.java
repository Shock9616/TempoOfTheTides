package org.group13.game.renderer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.rewards.BonusReward;
import org.group13.game.logic.tiles.Tile;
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
    private final float marginSide = 3f;
    private final float marginTop = 4f;

    private final float scoreboardOffsetY = 2.25f;
    private final float scoreboardScaleFactorX = 7f;
    private final float ScoreboardScaleFactorY = 4f;

    private final float heartOffsetX = 3.3f;


    private final OrthographicCamera camera;
    private final FitViewport viewport;
    private final SpriteBatch batch;
    private Level currentLevel;
    private float worldWidth;
    private float worldHeight;

    private float drawTimer;
    private float drawDuration;
    private boolean offBeat;
    private boolean drawBox;
    private float boxThickness;

    private float heartX;
    private float heartY;

    private int bpm;
    private float moveTime;

    private boolean isLevel2Lock;
    private boolean isLevel3Lock;
    private int highScore;

    private Texture background;
    private Sprite spriteBackground;

    private Texture barrier;
    private Sprite spriteBarrier;

    private Texture barrierGreen;
    private Sprite spriteBarrierGreen;

    private Texture floor;
    private Sprite spriteFloor;

    private Texture scoreboard;
    private Sprite spriteScoreboard;

    private Texture heart;
    private Sprite spriteHeart;

    private Texture bar;
    private Sprite spriteBar;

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

        //parameters for drawing trip status ui element
        drawTimer = 0f;
        drawDuration = 0.1f;
        offBeat = false;
        drawBox = false;
        boxThickness = 0.5f; // in world units

        //flag to check whether menu button should be greyed out
        isLevel2Lock = true;
        isLevel3Lock = true;
        highScore = 0;

        bpm = 0;

        camera = new OrthographicCamera();
        camera.setToOrtho(true, worldWidth, worldHeight);
        viewport = new FitViewport(worldWidth, worldHeight, camera);
        viewport.apply();

        camera.position.set(worldWidth / 2f, worldHeight / 2f, 0);
        camera.update();

        batch = new SpriteBatch();

        background = new Texture("textures/background.png");
        spriteBackground = new Sprite(background);

        barrier = new Texture("textures/barrier.png");
        spriteBarrier = new Sprite(barrier);

        barrierGreen = new Texture("textures/greenbarrier.png");
        spriteBarrierGreen = new Sprite(barrierGreen);

        floor = new Texture("textures/floor.png");
        spriteFloor = new Sprite(floor);

        scoreboard = new Texture("textures/scoreboard.png");
        spriteScoreboard = new Sprite(scoreboard);
        spriteScoreboard.setSize(3, 1);

        heart = new Texture("textures/heart.png");
        spriteHeart = new Sprite(heart);
        spriteHeart.setSize(1.5f, 1.5f);
        spriteHeart.setOriginCenter();

        //defines where to place heart sprite
        heartX = worldWidth/2f - spriteHeart.getWidth()/2f;
        heartY = worldHeight - marginTop + spriteHeart.getHeight();

        bar = new Texture("textures/bar.png");
        spriteBar = new Sprite(bar);
        spriteBar.setSize(0.2f, 1f);

        font = new BitmapFont(); // Use default font for now
        font.setUseIntegerPositions(false);
        font.setColor(Color.GOLD);
        font.getData().setScale(0.04f, -0.04f); // Flip vertically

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
        checkOffBeat();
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

        worldWidth = playableWidth + marginSide * 2f;
        worldHeight = playableHeight + marginTop * 2f;

        //defines where to place heart sprite
        heartX = worldWidth/2f - spriteHeart.getWidth()/2f;
        heartY = worldHeight - marginTop + spriteHeart.getHeight();

        bpm = currentLevel.getMusicHandler().getBpm();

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
     */
    private void drawBackground() {
        spriteBackground.setSize(1,1);
        spriteBarrier.setSize(1,1);
        spriteBarrierGreen.setSize(1,1);
        spriteFloor.setSize(1,1);

        //draw blue background
        for(int x = 0; x < worldWidth; x++){
            for(int y = 0; y < marginTop - 1; y++){
                //top
                spriteBackground.setPosition(x, y);
                spriteBackground.draw(batch);

                //bottom
                spriteBackground.setPosition(x, y + 1 + worldHeight - marginTop );
                spriteBackground.draw(batch);
            }
        }

        for(int y = (int) marginTop - 1; y < worldHeight - marginTop + 1; y++){
            for(int x = 0; x < marginSide - 1; x++){
                //left
                spriteBackground.setPosition(x, y);
                spriteBackground.draw(batch);

                //right
                spriteBackground.setPosition(x + 1 + worldWidth - marginSide, y);
                spriteBackground.draw(batch);
            }
        }

        //draw playable area border tiles
        Sprite current;

        int counter = 0;
        for(int x = (int) marginSide - 1; x < worldWidth - marginSide + 1; x++){
            //top
            current = (counter % 3 == 0) ? spriteBarrierGreen : spriteBarrier;
            current.setPosition(x, marginTop - 1);
            current.draw(batch);

            //bottom
            current = ((counter + 2) % 3 == 0) ? spriteBarrierGreen : spriteBarrier;
            current.setPosition(x, worldHeight - marginTop);
            current.draw(batch);

            counter++;
        }
        counter = 0;
        for(int y = (int) marginTop; y < worldHeight - marginTop; y++){
            //left
            current = (counter % 3 == 0) ? spriteBarrierGreen : spriteBarrier;
            current.setPosition(marginSide - 1, y);
            current.draw(batch);

            //right
            current = ((counter + 2) % 3 == 0) ? spriteBarrierGreen : spriteBarrier;
            current.setPosition(worldWidth - marginSide, y);
            current.draw(batch);

            counter++;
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
            sprite.setPosition(x + marginSide, y + marginTop);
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
            if(entity instanceof BonusReward b)
                if(!b.appeared())
                    continue;
            pos = entity.getPosition();
            x = pos.getX();
            y = pos.getY();
            sprite = entity.getSprite();
            sprite.setSize(1, 1);
            sprite.setPosition(x + marginSide, y + marginTop);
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

        float x = worldWidth/2f - spriteScoreboard.getWidth()/2f;
        float y = marginTop - scoreboardOffsetY;

        spriteScoreboard.setPosition(x,y);
        spriteScoreboard.draw(batch);

        font.draw(batch, scoreText,
                x + spriteScoreboard.getWidth()/scoreboardScaleFactorX,
                y + spriteScoreboard.getHeight()/ScoreboardScaleFactorY);

        drawBar();
        drawHeart();
    }

    /**
     * Handles smooth animation of rhythm bars
     * */
    private void drawBar(){
        float secondsPerBeat = 60f / bpm;
        float delta = Gdx.graphics.getDeltaTime();

        moveTime += delta;
        float progress = Math.min(moveTime / secondsPerBeat, 1f);
        float offsetLeft = (heartX - heartOffsetX) + progress;
        float offsetRight = (heartX + heartOffsetX) - progress;

        //left
        for(int x = 0; x < 4; x++){
            spriteBar.setPosition(offsetLeft + x, heartY + 1/4f);
            spriteBar.draw(batch);
        }

        //right
        for(int x = 0; x < 4; x++){
            spriteBar.setPosition(offsetRight - x + spriteHeart.getWidth(), heartY + 1/4f);
            spriteBar.draw(batch);
        }

        if(moveTime >= secondsPerBeat){
            moveTime -= secondsPerBeat;
        }
    }

    /**
     * Handles drawing the animation of the beating heart
     */
    private void drawHeart() {
        float secondsPerBeat = 60f / bpm;

        spriteHeart.setPosition(heartX,heartY);

        if(moveTime <= 0.125f || moveTime >= secondsPerBeat - 0.005){
            spriteHeart.setScale(1.25f);
        } else {
            spriteHeart.setScale(1);
        }

        spriteHeart.draw(batch);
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
        BitmapFont highScoreFont = menu.getHighScoreFont();
        int highScore = this.highScore;
        String scoreText = "High Score: " + highScore;
        setLevelButtonOpacity(sprites);

        for(Sprite s : sprites){
            s.draw(batch);
        }
        highScoreFont.draw(batch, scoreText, 0, 0);
    }

    /**
     * Helper method that switches opacity of level buttons in menu
     * depending on unlock status of level.
     *
     * @param sprites reference to button sprites stored as array
     * */
    private void setLevelButtonOpacity(ArrayList<Sprite> sprites){
        Color c = sprites.get(2).getColor();
        float opacity;
        opacity = isLevel2Lock ? 0.3f : 1f;
        sprites.get(2).setColor(c.r, c.g, c.b, opacity);

        opacity = isLevel3Lock ? 0.3f : 1f;
        sprites.get(3).setColor(c.r, c.g, c.b, opacity);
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

    /**
     * returns viewport object
     * */
    public Viewport getViewport() {
        return viewport;
    }
    /**
     * sets {@link this.isLevel2Lock} to
     * @param level2Lock value to be set
     * */
    public void setLevel2Lock(boolean level2Lock) {
        isLevel2Lock = level2Lock;
    }
    /**
     * sets {@link this.isLevel3Lock} to
     * @param level3Lock value to be set
     * */
    public void setLevel3Lock(boolean level3Lock) {
        isLevel3Lock = level3Lock;
    }
    /**
     * sets {@link this.highScore} to
     * @param highScore value to be set
     * */
    public void setHighScore(int highScore){
        this.highScore = highScore;
    }
}



