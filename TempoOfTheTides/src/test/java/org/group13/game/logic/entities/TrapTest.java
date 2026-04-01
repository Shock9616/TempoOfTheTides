package org.group13.game.logic.entities;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import org.group13.game.testLevels.testLevel6;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.*;

class TrapTest {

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

    @Test
    void testGetDamage(){
        testLevel6 test = testLevel6.getInstance();
        Entity[] entities = test.getEntities();
        Trap e = null;
        for(Entity entity:entities)
            if(entity instanceof Trap) {
                e = (Trap) entity;
                break;
            }
        assert(e != null);
        e.process(1);
        assertEquals(e.dealDamage(), 1);
        System.out.println("Trap test passed");
    }
}