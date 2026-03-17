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
import org.group13.game.menu.Menu;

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

    private Texture menu;
    private Sprite spriteMenu;

    private Texture level1;
    private Sprite spriteLevel1;

    private Texture level2;
    private Sprite spriteLevel2;

    private Texture trap;
    private Sprite spriteTrap;
    private BitmapFont font;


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

        menu = new Texture("textures/menu.png");
        spriteMenu = new Sprite(menu);

        level1 = new Texture("textures/level1.png");
        spriteLevel1 = new Sprite(level1);

        level2 = new Texture("textures/level2.png");
        spriteLevel2 = new Sprite(level2);

        spriteMenu.setSize(10, 1);
        spriteLevel1.setSize(10, 1);
        spriteLevel2.setSize(10,1);

        spriteMenu.setPosition(0, 0);
        spriteLevel1.setPosition(0, 2);
        spriteLevel2.setPosition(0, 4);

        font = new BitmapFont(); // Use default font for now
        font.setUseIntegerPositions(false);
        font.getData().setScale(0.05f, -0.05f); // Flip vertically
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

        drawBackground();
        drawTiles(level);
        drawEntities(level);
        drawHUD(level);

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

            switch (tile) {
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
            switch (entity) {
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
            sprite.setSize(1, 1);
            sprite.setPosition(x + marginLeftRight, y + marginTop);
            sprite.draw(batch);
        }
    }

    private void drawHUD(Level level) {
        int score = level.getScore();
        String scoreText = "Score: " + score;

        font.draw(batch, scoreText, camera.position.x - worldWidth / 2, camera.position.y - worldHeight / 2);
    }

    public boolean renderMenu(Menu menu) {
        float playableWidth = menu.getWidth();
        float playableHeight = menu.getHeight();

        worldWidth = playableWidth + marginLeftRight * 2f;
        worldHeight = playableHeight + marginTop * 2f;

        camera.viewportWidth = worldWidth;
        camera.viewportHeight = worldHeight;
        camera.position.set(playableWidth / 2f, playableHeight / 2f, 0);
        camera.update();

        viewport.setWorldSize(worldWidth, worldHeight);
        viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);

        boolean inMenu = getMouseInput(camera);

        clearScreen();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        drawMenu();
        batch.end();

        return inMenu;
    }

    private void drawMenu() {
        spriteMenu.draw(batch);
        spriteLevel1.draw(batch);
        spriteLevel2.draw(batch);
    }

    private boolean getMouseInput(Camera camera) {
        Vector3 mouse = new Vector3();
        mouse.set(Gdx.input.getX(), Gdx.input.getY(), 0);
        camera.unproject(mouse);
        float mouseX = mouse.x;
        float mouseY = mouse.y;

        //parameters for size of clickable area's of levelx
        float widthL1 = spriteLevel1.getWidth();
        float widthL2 = spriteLevel2.getWidth();

        float heightL1 = spriteLevel1.getHeight();
        float heightL2 = spriteLevel2.getHeight();

        float xL1 = spriteLevel1.getX();
        float xL2 = spriteLevel2.getX();

        float yL1 = spriteLevel1.getY();
        float yL2 = spriteLevel2.getY();

        boolean l1Box = mouseX >= xL1 &&
                mouseX <= xL1 + widthL1 &&
                mouseY >= yL1 &&
                mouseY <= yL1 + heightL1;

        boolean l2Box = mouseX >= xL2 &&
                mouseX <= xL2 + widthL2 &&
                mouseY >= yL2 &&
                mouseY <= yL2 + heightL2;

        //check if mouse in button and is left-clicked
        if (l1Box && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            System.out.println("select level 1");
            currentLevelNum = 1;
            return false;
        }
        if (l2Box && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            System.out.println("select level 2");
            currentLevelNum = 2;
            return false;
        }
        return true;

    }

    public int getCurrentLevelNum(){
        return currentLevelNum;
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
}
