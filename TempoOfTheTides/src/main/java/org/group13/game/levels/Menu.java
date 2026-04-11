package org.group13.game.levels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.music.MusicHandler;

import java.util.ArrayList;

/**
 * The main menu for the game
 */
public class Menu extends Level{
    private Texture tMenu;
    private Sprite spriteMenu;

    private Texture tLevel1;
    private Sprite spriteLevel1;

    private Texture tLevel2;
    private Sprite spriteLevel2;

    private Texture tLevel3;
    private Sprite spriteLevel3;

    private BitmapFont font;

    private ArrayList<Sprite> spriteList;


    /**
     * constructor that follows {@link Level} format.
     *
     * <p>calls super's constructor with size parameters</p>
     * */
    private Menu() {
        //TODO: use menu music and menu music handler
        super(10, 8);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("music/TempoOfTheTides_Menu.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }

    /**
     * singleton design pattern
     *
     * <p>returns an instance of Menu</p>
     *
     * @return an instance of Menu
     * */
    public static Menu getInstance() {
        if (!(instance instanceof Menu)) {
            changeLevel(new Menu());
        }
        return (Menu) instance;
    }

    /**
     * initializes textures and sprites related to menu. Major deviations from
     * regular {@link Level1} code to accommodate menu
     * */
    @Override
    protected void buildLayout() {
        //required?
        setStartTile(0, 0);
        setEndTile(width - 1, height - 1);

        //TODO: setup texture and sprites and add all sprites to {@Link spriteList}
        tMenu = new Texture("textures/menuBackground3.png");
        spriteMenu = new Sprite(tMenu);

        tLevel1 = new Texture("textures/level1.png");
        spriteLevel1 = new Sprite(tLevel1);

        tLevel2 = new Texture("textures/level2.png");
        spriteLevel2 = new Sprite(tLevel2);

        tLevel3 = new Texture("textures/level3.png");
        spriteLevel3 = new Sprite(tLevel3);

        spriteList = new ArrayList<>();
        spriteList.add(spriteMenu);
        spriteList.add(spriteLevel1);
        spriteList.add(spriteLevel2);
        spriteList.add(spriteLevel3);
        System.out.println("All sprites created (#68 Menu.java)");

        font = new BitmapFont();
        font.setUseIntegerPositions(false);
        font.setColor(Color.WHITE);
        font.getData().setScale(0.04f, -0.04f);

        //TODO: add implmentation for spriteLevel3 and more
        spriteMenu.setSize(16, 16);
        spriteLevel1.setSize(3, 1);
        spriteLevel2.setSize(3, 1);
        spriteLevel3.setSize(3, 1);

        spriteMenu.setPosition(0,0);
        spriteLevel1.setPosition(2.5f, 8);
        spriteLevel2.setPosition(6.5f, 8);
        spriteLevel3.setPosition(10.5f, 8);
    }

    /**
     * Get the Menu's list of {@link Sprite}s
     *
     * @return this.spriteList
     * */
    public ArrayList<Sprite> getSprites(){
        return spriteList;
    }

    /**
     * Get the {@linkplain BitmapFont Font} for the high score display
     *
     * @return this.font
     * */
    public BitmapFont getHighScoreFont(){
        return font;
    }
}
