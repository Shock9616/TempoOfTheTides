package org.group13.game;


import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.levels.Level;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.renderer.Renderer;
import org.group13.game.saveManager.Save;
import org.group13.game.saveManager.SaveManager;



public class Game implements ApplicationListener {
    private float screenWidth;
    private float screenHeight;

    private Level currentLevel;
    private Level[] levels;
    private InputHandler inputHandler;
    private Renderer renderer;

    private Save save;
    private SaveManager saveManager;

    private SpriteBatch batch;

    @Override
    public void create() {
        screenWidth = Gdx.graphics.getWidth();
        screenHeight = Gdx.graphics.getHeight();
        System.out.println(screenWidth);

        inputHandler = new InputHandler();
        renderer = new Renderer(screenWidth/64, screenHeight/64);
        //save = saveManager.readSave(save);
        batch = new SpriteBatch();

    }

    @Override
    public void resize(int i, int i1) {

    }

    @Override
    public void render() {
        batch.begin();
        renderer.renderFrame(currentLevel);
        //renderer.test(batch);
        batch.end();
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
