package org.group13.game.renderer;

import org.group13.game.levels.Level;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.rewards.BonusReward;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;

import java.lang.reflect.Proxy;
import java.util.ArrayList;

class RendererTest{

    private static TestRenderer renderer;
    private TestLevel1 testLevel1 = TestLevel1.getInstance();
    private TestLevel2 testLevel2 = TestLevel2.getInstance();


    /**
     * Set up headless environment for testing rendering
     * */
    @BeforeAll
    static void setUp() throws Exception {
        // Start headless LibGDX application
        new HeadlessApplication(new ApplicationAdapter() {});

        Gdx.files = new HeadlessFiles();
        Gdx.gl = (GL20) Proxy.newProxyInstance(
                GL20.class.getClassLoader(),
                new Class[]{ GL20.class },
                (proxy, method, args) -> {
                    String name = method.getName();

                    if (name.equals("glGenTexture")) return 1; // special case

                    // Return safe default values for primitive return types
                    Class<?> returnType = method.getReturnType();
                    if (returnType == int.class) return 0;
                    if (returnType == boolean.class) return false;
                    if (returnType == float.class) return 0f;
                    if (returnType == double.class) return 0d;
                    if (returnType == long.class) return 0L;

                    return null;
                }
        );
        Gdx.gl20 = Gdx.gl;
    }

    /**
     * Set up new Renderer before each test
     * */
    @BeforeEach
    void setUpRenderer() {
        renderer = new TestRenderer(3, 3);

        // Now you can safely set up a level without real GPU
        Level testLevel = TestLevel1.getInstance();
        renderer.setLevelParameters(testLevel);
    }

    /**
     * Check if level parameters are properly set up when levels change
     * */
    @Test
    void renderFrame_checkIfSetLevelParametersSet() {
        renderer.setLevelParameters(testLevel2);

        assertEquals(testLevel2.getWidth() + renderer.marginSide * 2f,renderer.worldWidth,  0.01f);
        assertEquals(testLevel2.getHeight() + renderer.marginTop * 2f,renderer.worldHeight,  0.01f);
    }

    /**
     * Checks if drawBackground correctly avoids drawing over playable area
     * */
    @Test
    void drawBackground_checkIfDrawAroundPlayable() {
        renderer.setLevelParameters(testLevel1);
        ArrayList<float[]> actualXY = renderer.drawBackground();
        float marginSide = renderer.marginSide;
        float marginTop = renderer.marginTop;

        //playable area pre-calculated based on 2x2 testLevel1
        float[][] forbiddenPoints = {
                {marginSide + 0, marginTop + 0},
                {marginSide + 1, marginTop + 0},
                {marginSide + 0, marginTop + 1},
                {marginSide + 1, marginTop + 1}
        };

        boolean anyForbidden = false;

        for (float[] xy : actualXY) {
            for (float[] fp : forbiddenPoints) {
                if (xy[0] == fp[0] && xy[1] == fp[1]) {
                    anyForbidden = true; //
                    break;
                }
            }
        }
        assertEquals(false,anyForbidden);
    }

    /**
     * Test if positions of tiles drawn by renderer matches that of the level
     */

    @Test
    void drawTiles_checkIfDrawnTilesMatch(){
        renderer.setLevelParameters(testLevel1);
        ArrayList<float[]> actualXY = renderer.drawTiles(testLevel1);
        float marginSide = renderer.marginSide;
        float marginTop = renderer.marginTop;

        //expected points of tiles
        float[][] expectedPoints = {
                {marginSide + 0, marginTop + 0},
                {marginSide + 1, marginTop + 0},
                {marginSide + 0, marginTop + 1},
                {marginSide + 1, marginTop + 1}
        };

        //check if number of points match
        assertEquals(expectedPoints.length, actualXY.size(), "Number of tiles mismatch");

        float epsilon = 0.0001f;

        //check if all expected points are accounted for
        for (float[] expected : expectedPoints) {
            boolean found = false;

            for (float[] actual : actualXY) {
                if (Math.abs(actual[0] - expected[0]) < epsilon &&
                        Math.abs(actual[1] - expected[1]) < epsilon) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "Missing expected point: (" + expected[0] + ", " + expected[1] + ")");
        }
    }

        /**
         * Test if positions of entities drawn by renderer matches that of the level
         * */
    @Test
    void drawEntities_checkIfDrawnEntitiesMatch(){
        renderer.setLevelParameters(testLevel1);
        ArrayList<float[]> actualXY = renderer.drawEntities(testLevel1);
        Entity[] entities = testLevel1.getEntities();
        float marginSide = renderer.marginSide;
        float marginTop = renderer.marginTop;

        boolean player = false;
        boolean barrier = false;
        boolean trap = false;
        boolean bonusReward = false;

        float epsilon = 0.0001f;

        //points(in terms of playable area) are as follows:
        // (0,0): player
        // (0,1): barrier
        // (1,0): trap
        // (1,1): bonus reward
        float[][] expectedPoints = {
                {marginSide + 0, marginTop + 0},
                {marginSide + 0, marginTop + 1},
                {marginSide + 1, marginTop + 0},
                {marginSide + 1, marginTop + 1}
        };

        for (Entity e : entities) {
            float x = e.getPosition().getX();
            float y = e.getPosition().getY();
            x += marginSide;
            y += marginTop;
            if (e instanceof Player) {
                assertTrue(Math.abs(x - expectedPoints[0][0]) < epsilon &&
                                Math.abs(y - expectedPoints[0][1]) < epsilon,
                        "Player not at (0,0)");
                player = true;
            } else if (e instanceof Barrier) {
                assertTrue(Math.abs(x - expectedPoints[1][0]) < epsilon &&
                                Math.abs(y - expectedPoints[1][1]) < epsilon,
                        "Barrier not at (0,1)");
                barrier = true;
            } else if (e instanceof Trap) {
                assertTrue(Math.abs(x - expectedPoints[2][0]) < epsilon &&
                                Math.abs(y - expectedPoints[2][1]) < epsilon,
                        "Trap not at (1,0)");
                trap = true;
            } else if (e instanceof BonusReward) {
                assertTrue(Math.abs(x - expectedPoints[3][0]) < epsilon &&
                                Math.abs(y - expectedPoints[3][1]) < epsilon,
                        "BonusReward not at (1,1)");
                bonusReward = true;
            } else {
                fail("Unknown entity type: " + e.getClass());
            }
        }

        //check if number of entities match
        assertEquals(expectedPoints.length, actualXY.size(), "Number of entities drawn mismatch");

        assertTrue(player, "Player missing");
        assertTrue(barrier, "Barrier missing");
        assertTrue(trap, "Trap missing");
        assertTrue(bonusReward, "BonusReward missing");
    }

    /**
     * Test if scoreboard x,y coords are calculated properly based on level size
     * */
    @Test
    void drawHUD_checkIfScoreBoardPositionMatch(){
        renderer.setLevelParameters(testLevel1);
        ArrayList<float[]> actualXY = renderer.drawHUD(testLevel1);


        float expectedX = renderer.worldWidth/2f - 0.5f + 1f/7f;
        float expectedY = 4f - 2.25f + 0.5f/4f;

        assertEquals(expectedX, actualXY.get(0)[0], "X coordinate miss-match");
        assertEquals(expectedY, actualXY.get(0)[1], "X coordinate miss-match");
    }

    /**
     * Check if all bars drawn at proper locations
     * */
    @Test
    void drawBar_checkIfBarElementsMatch(){
        renderer.setLevelParameters(testLevel1);
        ArrayList<float[]>[] leftRightBars = renderer.drawBar();
        float epsilon = 0.0001f;
        float expectedLeftX =  1f - 3.3f + renderer.delta/(60f/100f);
        float expectedRightX = 1f + 3.3f - renderer.delta/(60f/100f) + 1f;

        ArrayList<float[]> leftXY = leftRightBars[0];
        ArrayList<float[]> rightXY = leftRightBars[1];

        assertEquals(4, leftXY.size(),"left bars missing");
        assertEquals(4, rightXY.size(),"right bars missing");

        for(int left = 0; left < leftXY.size(); left++){
            assertEquals((expectedLeftX + left), leftXY.get(left)[0], left + " left bar X coordinates mismatch");
            assertEquals(renderer.heartY + 0.25f, leftXY.get(left)[1], left + " left bar Y coordinates mismatch");
        }

        for(int right = 0; right < rightXY.size(); right++){
            assertEquals((expectedRightX - right), rightXY.get(right)[0], right + " right bar X coordinates mismatch");
            assertEquals(renderer.heartY + 0.25f, rightXY.get(right)[1], right + " right bar Y coordinates mismatch");
        }
    }

    /**
     * Test if all flags are properly set when game needs to draw box around HUD
     * */
    @Test
    void checkOffBeat_verifyOffBeatFlagUpdates(){
        renderer.setLevelParameters(testLevel1);

        //test if player tripped (ie offBeat = true)
        renderer.offBeat = true;
        renderer.checkOffBeat();
        assertTrue(renderer.drawBox, "expected drawBox = true");

        //check if offBeat flat properly resets
        assertFalse(renderer.offBeat, "expected offBeat = false");
    }

    }