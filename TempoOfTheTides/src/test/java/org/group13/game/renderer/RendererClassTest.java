package org.group13.game.renderer;

import org.group13.game.levels.Level;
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

class RendererClassTest {

    private static TestRenderer renderer;
    private TestLevel1 testLevel1 = TestLevel1.getInstance();
    private TestLevel2 testLevel2 = TestLevel2.getInstance();

    @Mock
    ShaderProgram shaderMock;

    /**
     * Set up headless environment for testing rendering
     * */
    @BeforeAll
    static void setUp() throws Exception {
        // Start headless LibGDX application
        new HeadlessApplication(new ApplicationAdapter() {});

        // File handling in headless mode
        Gdx.files = new HeadlessFiles();

        // Create a GL20 proxy that safely returns defaults for all primitive methods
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

                    // For objects, null is safe
                    return null;
                }
        );

        // GL20 and GL30 references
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

}