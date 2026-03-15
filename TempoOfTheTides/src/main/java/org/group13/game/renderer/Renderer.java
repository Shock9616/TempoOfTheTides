package org.group13.game.renderer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.graphics.Color;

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

    private Texture background;
    private Sprite spriteBackground;

    private Texture barrier;
    private Sprite spriteBarrier;

    private Texture bonusReward;
    private Sprite spriteBonusReward;

    private Texture endtile;
    private Sprite spriteEndtile;

    private Texture floor;
    private Sprite spriteFloor;

    private Texture greenbarrier;
    private Sprite spriteGreenbarrier;

    private Texture pirate;
    private Sprite spritePirate;

    private Texture reward;
    private Sprite spriteReward;

    private Texture robber;
    private Sprite spriteRobber;

    private Texture starttile;
    private Sprite spriteStarttile;

    private Texture trap;
    private Sprite spriteTrap;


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

        background = new Texture("textures/background.png");
        spriteBackground = new Sprite(background);

        barrier = new Texture("textures/barrier.png");
        spriteBarrier = new Sprite(barrier);

        bonusReward = new Texture("textures/bonus reward.png");
        spriteBonusReward = new Sprite(bonusReward);

        endtile = new Texture("textures/endtile.png");
        spriteEndtile = new Sprite(endtile);

        floor = new Texture("textures/floor.png");
        spriteFloor = new Sprite(floor);

        greenbarrier = new Texture("textures/greenbarrier.png");
        spriteGreenbarrier = new Sprite(greenbarrier);

        pirate = new Texture("textures/pirate.png");
        spritePirate = new Sprite(pirate);

        reward = new Texture("textures/reward.png");
        spriteReward = new Sprite(reward);

        robber = new Texture("textures/robber.png");
        spriteRobber = new Sprite(robber);

        starttile = new Texture("textures/starttile.png");
        spriteStarttile = new Sprite(starttile);

        trap = new Texture("textures/trap.png");
        spriteTrap = new Sprite(trap);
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
        spriteBackground.setSize(1,1);
        spriteBackground.setPosition(x, y);
        spriteBackground.draw(batch);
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
        drawTiles(level);
        drawEntities(level);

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

        /*for(int x = 0; x < worldWidth; x++){
            for(int y = 0; y < worldHeight; y++){
                if(x == 0 || x == worldWidth-1 || y == 0 || y == 1 ||
                        y == worldHeight-1 || y == worldHeight - 2){
                    spriteBackground.setSize(1,1);
                    spriteBackground.setPosition(x, y);
                    spriteBackground.draw(batch);
                }
            }
        } */
    }

    /**
     * Renders all Tile objects within the level
     *
     * @param level contains tile data to be rendered
     * */
    private void drawTiles(Level level){
        Position pos;
        Sprite sprite;

        float x;
        float y;
        Tile[] tiles = level.getTiles();

        for (Tile tile : tiles){
            pos = tile.getPosition();
            x = pos.getX();
            y = pos.getY();

            switch(tile){
                case StartTile st -> {
                    sprite = spriteStarttile;
                }
                case EndTile et -> {
                    sprite = spriteEndtile;
                }
                default -> {
                    sprite = spriteFloor;
                }
            }
            sprite.setSize(1,1);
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
        Position pos;
        Sprite sprite;

        float x;
        float y;
        Entity[] entities = level.getEntities();

        for (Entity entity : entities){
            pos = entity.getPosition();
            x = pos.getX();
            y = pos.getY();
            switch(entity){
                case Barrier b -> {
                    sprite = spriteBarrier;
                }
                case Enemy e -> {
                    sprite = spritePirate;
                }
                case Trap t -> {
                    sprite = spriteTrap;
                }
                case BonusReward br -> {
                    sprite = spriteBonusReward;
                }
                case RegularReward rr -> {
                    sprite = spriteReward;
                }
                case Player p -> {
                    sprite = spriteRobber;
                }
                default -> {
                    sprite = spriteFloor;
                }

            }
            sprite.setSize(1,1);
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
        background.dispose();
    }
}
