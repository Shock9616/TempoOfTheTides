package org.group13.game;


import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.levels.Level;
import org.group13.game.levels.Level1;
import org.group13.game.levels.Level2;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.rewards.Reward;
import org.group13.game.menu.Menu;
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
 * */
public class Game implements ApplicationListener {
    private Level currentLevel;
    private int currentLevelNum;
    private Menu menu;
    private static boolean inMenu;

    private Level[] levels;
    private Renderer renderer;

    private Player player;
    private ArrayList<Entity> enemies;
    private ArrayList<Entity> rewards;

    private Save save;
    private SaveManager saveManager;

    private SpriteBatch batch;

    /**
     * Initializes the core objects and variables.
     *
     * <p>This method is called once when the application is created. It retrieves
     * the current screen dimensions initializes key components of the application
     * such as {@link InputHandler} for input processing and the {@link Renderer}
     * for rendering game elements.</p>
     * */
    @Override
    public void create() {
        currentLevel = Level1.getInstance();
        currentLevelNum = 1;

        menu = new Menu();
        inMenu = true;

        renderer = new Renderer(15, 10);

        player = null;
        enemies = new ArrayList<>();
        rewards = new ArrayList<>();

        for (Entity e : currentLevel.getEntities()){
            if (e instanceof Player){
                player = (Player) e;
                System.out.println("Player found");
            }
            else if (e instanceof Enemy){
                enemies.add(e);
            }else if (e instanceof Reward){
                rewards.add(e);
            }
        }
        saveManager = new SaveManager();
        save = saveManager.readSave();
        //note: to change hi-score, level lock, use save.set___()
        //only use saveManager.writeSave(save) to write to save.csv

        batch = new SpriteBatch();
    }

    /**
     * Called when the application window is resized.
     *
     * @param x the new width of the window in pixels
     * @param y the new height of the window in pixels
     *  */
    @Override
    public void resize(int x, int y) {
        renderer.resize(x,y);
    }

    /**
     * Updates and processes all actions and events for the current frame.
     *
     * <p>This method is called once per frame by the game loop and is responsible
     * for coordinating the logic and rendering of the frame.</p>
     */
    @Override
    public void render() {
        if(!inMenu){
            input();
            logic();
            draw();
        }
        else {
            drawMenu();

            currentLevelNum = renderer.getCurrentLevelNum();
            switch(currentLevelNum){
                case 1:
                    currentLevel = Level1.getInstance();
                    break;
                case 2:
                    currentLevel = Level2.getInstance();
                    break;
                default:
                    currentLevel = Level1.getInstance();
                    break;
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
    private void draw(){
        batch.begin();
        renderer.renderFrame(currentLevel);
        batch.end();
    }

    private void drawMenu(){
        batch.begin();
        inMenu = renderer.renderMenu(this.menu);
        batch.end();
    }

    /**
     * Calculates all logic for enemy movements
     * */
    private void logic(){
        float delta = Gdx.graphics.getDeltaTime();
        for(Entity e : enemies){
            e.process(delta);
        }
        Iterator<Entity> it = rewards.iterator();
        while (it.hasNext()){
            Entity e = it.next();
            e.process(delta);
            if (!e.currentTile().containEntity(e))
                it.remove();
        }
    }
    /**
     * Applies player movement from inputs
     * */
    private void input(){
        float delta = Gdx.graphics.getDeltaTime();
        player.process(delta);
    }

    public static void setInMenu(boolean state){
        inMenu = state;
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void dispose() {

    }
}