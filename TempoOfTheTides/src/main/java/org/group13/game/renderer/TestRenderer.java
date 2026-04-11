package org.group13.game.renderer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.viewport.FitViewport;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.tiles.Tile;

import java.util.ArrayList;

/**
 * A mock version of a {@link Renderer} for testing render calculations
 */
public class TestRenderer{
    /// The width of the world in world units
    public float worldWidth;
    /// The width of the world in world units
    public float worldHeight;
    /// The margin outside the playable area on the sides
    public float marginSide = 3f;
    /// The margin outside the playable area on the top
    public float marginTop = 4f;

    /// The x coordinate of the heart
    public float heartX = 1f;
    /// The y coordinate of the heart
    public float heartY = 1f;
    /// The width of the heart
    public float spriteHeartWidth = 1f;

    /// The width of the playable area
    public float playableWidth;
    /// The height of the playable area
    public float playableHeight;

    /// The width of the scoreboard sprite
    public float spriteScoreboardWidth;
    /// The height of the scoreboard sprite
    public float spriteScoreboardHeight;

    /// The camera for the renderer
    public OrthographicCamera camera;
    /// The viewport for the renderer
    public FitViewport viewport;

    /// The bpm of the currently playing song
    public int bpm = 100;

    /// The amount of time that has passed since the last frame
    public float delta;

    /// Indicates whether a player input happened on or off the beat of the music
    public boolean offBeat;
    /// Whether the box should be drawn
    public boolean drawBox;
    /// Whether the timer should be drawn
    public float drawTimer;
    /// How long the draw should be
    public float drawDuration = 0.1f;


    /**
     * Constructs a new TestRenderer with specified world dimensions.
     * TestRenderer is used to simulate calculations of Renderer without
     * calls to LibGDX's rendering, allowing for automatic testing. Note,
     * wrapper methods calling libGDX's methods are not included to reduce
     * redundancy
     *
     *
     * @param worldWidth  The width of the game in world units.
     * @param worldHeight The height of the game in world units.
     *
     */
    public TestRenderer(float worldWidth, float worldHeight) {
        worldWidth = 0;
        spriteScoreboardWidth = 1;
        spriteScoreboardHeight = 0.5f;

    }

    /**
     * calculates new this.worldWidth and this.worldHeight according to
     * new level specifications
     *
     * @param level passes a reference to get new level parameters
     * */
    public void setLevelParameters(Level level) {
        playableWidth = level.getWidth();
        playableHeight = level.getHeight();

        worldWidth = playableWidth + marginSide * 2f;
        worldHeight = playableHeight + marginTop * 2f;
       }

    /**
     * Calculates new positions to place background tiles.
     *
     * @return an arrayList of arrays of floats for test verification
     * */
    public ArrayList<float[]> drawBackground() {
        ArrayList<float[]> xy = new ArrayList<>();


        for(int x = 0; x < worldWidth; x++){
            for(int y = 0; y < marginTop - 1; y++){
                //top
                xy.add(new float[]{x,y});

                //bottom
                xy.add(new float[]{x,y + 1 + worldHeight - marginTop});
            }
        }

        for(int y = (int) marginTop - 1; y < worldHeight - marginTop + 1; y++){
            for(int x = 0; x < marginSide - 1; x++){
                //left
                xy.add(new float[]{x,y});

                //right
                xy.add(new float[]{x + 1 + worldWidth - marginSide, y});
            }
        }

        //draw playable area border tiles
        int counter = 0;
        for(int x = (int) marginSide - 1; x < worldWidth - marginSide + 1; x++){
            //top
            xy.add(new float[]{x,marginTop-1});

            //bottom
            xy.add(new float[]{x, worldHeight - marginTop});
        }
        counter = 0;
        for(int y = (int) marginTop; y < worldHeight - marginTop; y++){
            //left
            xy.add(new float[]{marginSide - 1, y});
            //right
            xy.add(new float[]{worldWidth - marginSide, y});
        }
    return xy;
    }

    /**
     * Calculates all tiles x and y values
     *
     * @param level the {@link Level} being rendered
     * @return an arrayList of arrays of float for test verification
     * */
    public ArrayList<float[]> drawTiles(Level level) {
        ArrayList<float[]> xy = new ArrayList<>();
        Position pos;
        float x;
        float y;
        Tile[] tiles = level.getTiles();

        for (Tile tile : tiles) {
            pos = tile.getPosition();
            x = pos.getX();
            y = pos.getY();

            xy.add(new float[]{x + marginSide,y + marginTop});
        }

        return xy;
    }

    /**
     * Calculates all entities x and y values
     *
     * @param level the {@link Level} being rendered
     * @return an arrayList of arrays of floats for test verification
     * */
    public ArrayList<float[]> drawEntities(Level level) {
        Position pos;
        ArrayList<float[]> xy = new ArrayList<>();
        float x;
        float y;
        Entity[] entities = level.getEntities();

        for (Entity entity : entities) {
            pos = entity.getPosition();
            x = pos.getX();
            y = pos.getY();

            xy.add(new float[]{x + marginSide,y + marginTop});
        }
        return xy;
    }

/**
 * calculates scoreboard x and y values
 *
 * @param level the {@link Level} being rendered
 * @return an arrayList of lists of floats for test verification
 * */
    public ArrayList<float[]> drawHUD(Level level) {
        ArrayList<float[]> xy = new ArrayList<>();

        float x = worldWidth/2f - spriteScoreboardWidth/2f;
        float y = marginTop - 2.25f;

        xy.add(new float[]{x + spriteScoreboardWidth/7f,
                y + spriteScoreboardHeight/4f});

        return xy;
    }

    /**
     * calculates new position of bars after 1 frame
     *
     * @return an array of arrayLists of arrays of floats for test verification
     * */
    public ArrayList<float[]>[] drawBar(){
        float secondsPerBeat = 60f / bpm;
        this.delta = Gdx.graphics.getDeltaTime();
        float moveTime = 0;
        ArrayList<float[]> leftBar = new ArrayList<>();
        ArrayList<float[]> rightBar = new ArrayList<>();
        ArrayList<float[]>[] arrayOfLists = new ArrayList[2];

        arrayOfLists[0] = leftBar;
        arrayOfLists[1] = rightBar;

        moveTime += delta;
        float progress = Math.min(moveTime / secondsPerBeat, 1f);
        float offsetLeft = (heartX - 3.3f) + progress;
        float offsetRight = (heartX + 3.3f) - progress;

        //left
        for(int x = 0; x < 4; x++){
            leftBar.add(new float[]{offsetLeft + x, heartY + 0.25f});
        }

        //right
        for(int x = 0; x < 4; x++){
            rightBar.add(new float[]{offsetRight - x + spriteHeartWidth, heartY + 0.25f});
        }

        if(moveTime >= secondsPerBeat){
            moveTime -= secondsPerBeat;
        }

        return arrayOfLists;
    }

    /**
     * sets flags based on player state
     * */
    public void checkOffBeat(){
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
                System.out.println("call drawBox()");
                //calls draw method
            }
        }
    }




}
