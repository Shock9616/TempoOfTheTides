package org.group13.game;


import com.badlogic.gdx.ApplicationListener;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.levels.Level;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.renderer.Renderer;

public class Game implements ApplicationListener {

    private Level currentLevel;
    private Level[] levels;
    private InputHandler inputHandler;
    private Renderer renderer;

    @Override
    public void create() {

        inputHandler = new InputHandler();
        renderer = new Renderer(50, 30);



    }

    @Override
    public void resize(int i, int i1) {

    }

    @Override
    public void render() {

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
