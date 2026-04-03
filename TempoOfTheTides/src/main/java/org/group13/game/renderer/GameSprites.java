package org.group13.game.renderer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class GameSprites {
    public Sprite background;
    public Sprite barrier;
    public Sprite barrierGreen;
    public Sprite floor;
    public Sprite scoreboard;
    public Sprite heart;
    public Sprite bar;

    /**
     * Initializes all sprites and sets their sizes in world units
     * */
    public GameSprites(){
        background = new Sprite(new Texture(Gdx.files.internal("textures/background.png")));
        barrier = new Sprite(new Texture(Gdx.files.internal("textures/barrier.png")));
        barrierGreen = new Sprite(new Texture(Gdx.files.internal("textures/greenbarrier.png")));
        floor = new Sprite(new Texture(Gdx.files.internal("textures/floor.png")));
        scoreboard = new Sprite(new Texture(Gdx.files.internal("textures/scoreboard.png")));
        heart = new Sprite(new Texture(Gdx.files.internal("textures/heart.png")));
        bar = new Sprite(new Texture(Gdx.files.internal("textures/bar.png")));

        background.setSize(1, 1);
        barrier.setSize(1, 1);
        barrierGreen.setSize(1, 1);
        floor.setSize(1, 1);
        scoreboard.setSize(3, 1);
        heart.setSize(1.5f, 1.5f);
        heart.setOriginCenter();
        bar.setSize(0.2f, 1f);
    }
    /**
     * Disposes all sprites
     * */
    public void dispose(){
        background.getTexture().dispose();
        barrier.getTexture().dispose();
        barrierGreen.getTexture().dispose();
        floor.getTexture().dispose();
        scoreboard.getTexture().dispose();
        heart.getTexture().dispose();
        bar.getTexture().dispose();
    }

}
