package org.group13.game.renderer;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.viewport.FitViewport;
import org.group13.game.levels.Level;

import java.util.ArrayList;

public class TestRenderer{
    public float worldWidth;
    public float worldHeight;
    public float marginSide = 3f;
    public float marginTop = 4f;

    public float playableWidth;
    public float playableHeight;

    public OrthographicCamera camera;
    public FitViewport viewport;

    public int bpm;


    /**
     * Constructs a new TestRenderer with specified world dimensions.
     *
     * <p>Camera is initialized and positioned at center of world</p>
     *
     * @param worldWidth  The width of the game in world units.
     * @param worldHeight The height of the game in world units.
     *
     */
    public TestRenderer(float worldWidth, float worldHeight) {
        worldWidth = 0;

    }


    public void setLevelParameters(Level level) {
        playableWidth = level.getWidth();
        playableHeight = level.getHeight();

        worldWidth = playableWidth + marginSide * 2f;
        worldHeight = playableHeight + marginTop * 2f;
       }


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

}
