package org.group13.game;


import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.Viewport;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.levels.*;

import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.player.playerState.TripState;
import org.group13.game.logic.entities.rewards.Reward;
import org.group13.game.renderer.Renderer;
import org.group13.game.saveManager.Save;
import org.group13.game.saveManager.SaveManager;

import java.util.ArrayList;
import java.util.Iterator;


/**
 * Main game class responsible for managing the application lifecycle
 *
 * <p>Implements {@link ApplicationListener} to coordinate between draw calls,
 * logic processes and save file management and initializes primary game objects. </p>
 *
 */
public class Game implements ApplicationListener {
    private Level currentLevel;
    private boolean updateEntities; //check if {@link enemies,rewards} need to be updated

    private Level[] levels;
    private Renderer renderer;

    private Player player;
    private ArrayList<Entity> enemies;
    private ArrayList<Entity> rewards;
    private ArrayList<Sprite> menuSprites;

    private Save save;
    private SaveManager saveManager;

    private boolean isLevel2Lock;
    private boolean isLevel3Lock;
    private int highScore;


    private SpriteBatch batch;

    /**
     * The base class that brings together all game logic and rendering
     */
    public Game() {
    }

    /**
     * Initializes the core objects and variables.
     *
     * <p>This method is called once when the application is created. It retrieves
     * the current screen dimensions initializes key components of the application
     * such as {@link InputHandler} for input processing and the {@link Renderer}
     * for rendering game elements.</p>
     *
     */
    @Override
    public void create() {
        currentLevel = Menu.getInstance();
        Menu menu = (Menu) currentLevel;
        menuSprites = menu.getSprites();

        updateEntities = false;

        renderer = new Renderer(15, 10);

        player = null;
        enemies = new ArrayList<>();
        rewards = new ArrayList<>();

        saveManager = new SaveManager();
        save = saveManager.readSave();
        isLevel2Lock = save.getLevel2();
        isLevel3Lock = save.getLevel3();
        highScore = save.getHighScore();
        updateRendererState();
        //note: to change hi-score, level lock, use save.set___()
        //only use saveManager.writeSave(save) to write to save.csv

        batch = new SpriteBatch();
    }

    /**
     * Called when the application window is resized.
     *
     * @param x the new width of the window in pixels
     * @param y the new height of the window in pixels
     *
     */
    @Override
    public void resize(int x, int y) {
        renderer.resize(x, y);
    }

    /**
     * Updates and processes all actions and events for the current frame.
     *
     * <p>This method is called once per frame by the game loop and is responsible
     * for coordinating the logic and rendering of the frame.</p>
     */
    @Override
    public void render() {
        //updates all entities, if the if statement passes, means level has changed
        if (updateEntities) {
            //updateMusic();
            updateRendererState();
            updateEntitiesArray();
            //updateSave();
        }

        if (currentLevel instanceof Menu) {
            //updateSave();
            draw();
            inputMenu();
        } else {
            input();
            logic();
            draw();
            updateEntities = false;

            if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                currentLevel.getMusicHandler().stopLoop();
                currentLevel = Menu.getInstance();
                updateEntities = true;
            }
        }
    }

    /**
     * Renders all drawable elements to the screen.
     *
     * <p>This method begins a {@link SpriteBatch}, using the {@link Renderer}
     * for drawing all drawables, and then ends the batch to submit the draw calls
     * to the GPU.</p>
     */
    private void draw() {
        batch.begin();
        renderer.renderFrame(currentLevel);
        batch.end();
    }

    /**
     * Calculates all logic
     *
     * <p>processes enemies movement logic, and updates lists of
     * entities on map. Also checks if player has tripped and if
     * they have won the game</p>
     *
     */
    private void logic() {
        // Check if the player won the game on the last frame
        if (currentLevel.isWon()) {
            updateSave();
            updateMusic();
            isLevel2Lock = save.getLevel2();
            isLevel3Lock = save.getLevel3();
            currentLevel = Menu.getInstance();
        }

        // Check if the player has lost the game on the last frame
        if (currentLevel.isLost()) {
            updateMusic();
            isLevel2Lock = save.getLevel2();
            isLevel3Lock = save.getLevel3();
            currentLevel = Menu.getInstance();
        }

        float delta = Gdx.graphics.getDeltaTime();
        for (Entity e : enemies) {
            e.process(delta);
        }
        Iterator<Entity> it = rewards.iterator();
        while (it.hasNext()) {
            Entity e = it.next();
            e.process(delta);
            if (!e.currentTile().containEntity(e))
                it.remove();
        }
        if (player.getState() instanceof TripState) {
            renderer.setOffBeat(true);
        }
    }

    /**
     * Applies player movement from inputs
     *
     */
    private void input() {
        float delta = Gdx.graphics.getDeltaTime();
        player.process(delta);
    }

    /**
     * handles mouse inputs when in {@link this.menu} level
     *
     * <p>creates and checks if user clicks on button in menu.
     * Updates {@link this.currentLevel} accordingly if new level selected</p>
     *
     */
    private void inputMenu() {
        Camera camera = renderer.getCamera();
        Viewport viewport = renderer.getViewport();

        Vector3 mouse = new Vector3();
        mouse.set(Gdx.input.getX(), Gdx.input.getY(), 0);
        viewport.unproject(mouse);
        float mouseX = mouse.x;
        float mouseY = mouse.y;

        //in menuSprites, order is always top to bottom
        //0:TempoOfTides logo, 1:Level1 button ...
        //parameters for size of clickable area's of levelx
        float widthL1 = menuSprites.get(1).getWidth();
        float widthL2 = menuSprites.get(2).getWidth();
        float widthL3 = menuSprites.get(3).getWidth();


        float heightL1 = menuSprites.get(1).getHeight();
        float heightL2 = menuSprites.get(2).getHeight();
        float heightL3 = menuSprites.get(3).getHeight();


        float xL1 = menuSprites.get(1).getX();
        float xL2 = menuSprites.get(2).getX();
        float xL3 = menuSprites.get(3).getX();


        float yL1 = menuSprites.get(1).getY();
        float yL2 = menuSprites.get(2).getY();
        float yL3 = menuSprites.get(3).getY();

        boolean l1Box = mouseX >= xL1 &&
                mouseX <= xL1 + widthL1 &&
                mouseY >= yL1 &&
                mouseY <= yL1 + heightL1;

        boolean l2Box = mouseX >= xL2 &&
                mouseX <= xL2 + widthL2 &&
                mouseY >= yL2 &&
                mouseY <= yL2 + heightL2;

        boolean l3Box = mouseX >= xL3 &&
                mouseX <= xL3 + widthL3 &&
                mouseY >= yL3 &&
                mouseY <= yL3 + heightL3;

        Level newLevel = null;

        //check if mouse in button and is left-clicked
        if (l1Box && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            System.out.println("select level 1 Game.java");
            newLevel = Level1.getInstance();

        }
        if (l2Box && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT) && !isLevel2Lock) {
            System.out.println("select level 2 Game.java");
            newLevel = Level2.getInstance();
        }

        if (l3Box && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT) && !isLevel3Lock) {
            System.out.println("select level 3 Game.java");
            newLevel = Level3.getInstance();
        }

        if (newLevel != null) {
            this.updateMusic();
            currentLevel = newLevel;
            updateEntities = true; //tell game to update entities since level change
        }

    }

    /**
     * updates {@link this.save} by checking if levels were beat
     * or if new highscore obtained
     *
     */
    private void updateSave() {
        if (currentLevel instanceof Level1 && currentLevel.isWon()) {
            System.out.println("level 2 unlocked game.java");
            save.setLevel2Locked(false);
            renderer.setLevel2Lock(false);
        }
        if (currentLevel instanceof Level2 && currentLevel.isWon()) {
            System.out.println("level 3 is unlocked game.java");
            save.setLevel3Locked(false);
            renderer.setLevel3Lock(false);
        }
        if (highScore < currentLevel.getScore()) {
            System.out.println("new high score game.java");
            save.setHighScore(currentLevel.getScore());
            renderer.setHighScore(currentLevel.getScore());
        }
        saveManager.writeSave(save);
    }

    /**
     * Updates EntitiesArray
     *
     * <p>when new level loaded, this method should be called in order
     * to load all new entities</p>
     *
     */
    private void updateEntitiesArray() {
        if (this.currentLevel instanceof Menu) {
            return;
        }
        Level currentLevel = this.currentLevel;

        enemies.clear();
        rewards.clear();

        for (Entity e : currentLevel.getEntities()) {
            if (e instanceof Player) {
                player = (Player) e;
                System.out.println("Player found Game.java");
            } else if (e instanceof Enemy) {
                enemies.add(e);
            } else if (e instanceof Reward) {
                rewards.add(e);
            }
        }
    }

    /**
     * Updates all local variables of {@link this.renderer} to match
     * that of {@link Game}
     *
     */
    private void updateRendererState() {
        renderer.setLevel2Lock(isLevel2Lock);
        renderer.setLevel3Lock(isLevel3Lock);
        renderer.setHighScore(highScore);
    }

    private void updateMusic() {
        currentLevel.getMusicHandler().stopLoop();
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void dispose() {
        renderer.dispose();
    }
}