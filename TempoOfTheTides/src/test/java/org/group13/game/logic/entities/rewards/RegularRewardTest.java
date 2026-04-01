package org.group13.game.logic.entities.rewards;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.tiles.Tile;
import org.group13.game.testLevels.testLevel1;
import org.group13.game.testLevels.testLevel2;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.*;

class RegularRewardTest {
    /**
     * Basic setting.
     */
    @BeforeAll
    static void setUp() throws Exception{
        new HeadlessApplication(new ApplicationAdapter() {});
        Gdx.files = new HeadlessFiles();
        Gdx.gl = (GL20) Proxy.newProxyInstance(
                GL20.class.getClassLoader(),
                new Class[] { GL20.class },
                (proxy, method, args) -> {
                    if (method.getName().equals("glGenTexture")) return 1;
                    return null;
                }
        );
        Gdx.gl20 = Gdx.gl;
    }

    /**
     * Test the situation of player not on the reward tile
     */
    @Test
    void testPlayerNotOnTheReward(){
        testLevel1 test = testLevel1.getInstance();
        Entity[] entities = test.getEntities();
        RegularReward e = null;
        for(Entity entity:entities)
            if(entity instanceof RegularReward) {
                e = (RegularReward) entity;
                break;
            }
        assert(e != null);
        assertEquals(e.collect(), 10);
        e.process(1);
        assertEquals(test.getScore(), 5);
        System.out.println("Test Player Not On The Reward passed");
    }

    /**
     * Test the situation of player on the reward tile
     */
    @Test
    void testPlayerOnTheReward(){
        testLevel2 test = testLevel2.getInstance();
        Entity[] entities = test.getEntities();
        RegularReward e = null;
        for(Entity entity:entities)
            if(entity instanceof RegularReward) {
                e = (RegularReward) entity;
                break;
            }
        assert(e != null);
        e.process(1);
        assertEquals(test.getScore(), 15);
        Position p = e.getPosition();
        Tile t = test.getTileAt(p.getX(), p.getY());
        assertTrue(!t.containEntity(e));
        System.out.println("Test Player On The Reward passed");
    }
}