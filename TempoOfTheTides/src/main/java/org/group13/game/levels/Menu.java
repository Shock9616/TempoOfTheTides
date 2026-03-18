package org.group13.game.levels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.music.MusicHandler;

import java.util.ArrayList;

public class Menu extends Level{
    private Texture tMenu;
    private Sprite spriteMenu;

    private Texture tLevel1;
    private Sprite spriteLevel1;

    private Texture tLevel2;
    private Sprite spriteLevel2;

    private Texture tLevel3;
    private Sprite spriteLevel3;

    private ArrayList<Sprite> spriteList;


    private Menu() {

        //TODO: use menu music and menu music handler
        super(10, 10);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }

    public static Menu getInstance() {
        if (!(instance instanceof Menu)) {
            changeLevel(new Menu());
        }
        return (Menu) instance;
    }

    @Override
    protected void buildLayout() {
        //required?
        setStartTile(0, 0);
        setEndTile(width - 1, height - 1);

        //TODO: setup texture and sprites and add all sprites to {@Link spriteList}
        tMenu = new Texture("textures/menu.png");
        spriteMenu = new Sprite(tMenu);

        tLevel1 = new Texture("textures/level1.png");
        spriteLevel1 = new Sprite(tLevel1);

        tLevel2 = new Texture("textures/level2.png");
        spriteLevel2 = new Sprite(tLevel2);

        //not done
        //tLevel2 = new Texture("textures/level2.png");
        //spriteLevel2 = new Sprite(tLevel2);

        spriteList = new ArrayList<>();
        spriteList.add(spriteMenu);
        spriteList.add(spriteLevel1);
        spriteList.add(spriteLevel2);
        //spriteList.add(spriteLevel3);
        System.out.println("All sprites created (#68 Menu.java)");


        //TODO: add implmentation for spriteLevel3 and more
        spriteMenu.setSize(10, 1);
        spriteLevel1.setSize(10, 1);
        spriteLevel2.setSize(10, 1);
        //spriteLevel3.setSize(10, 1);

        spriteMenu.setPosition(1,0);
        spriteLevel1.setPosition(1, 2);
        spriteLevel2.setPosition(1, 4);
    }

    public ArrayList<Sprite> getSprites(){
        return spriteList;
    }



}
