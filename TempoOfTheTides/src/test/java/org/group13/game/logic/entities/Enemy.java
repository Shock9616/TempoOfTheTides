package org.group13.game.logic.entities;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import org.group13.game.levels.Level;
import org.group13.game.testLevels.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.*;

class EnemyTest{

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
     * Enemy process method.
     *
     * @param test  the test level
     * @return      the first enemy in this level
     */
    static Enemy enemyProcessing(Level test){
        Entity[] entities = test.getEntities();
        Enemy e = null;
        for(Entity entity:entities)
            if(entity instanceof Enemy) {
                e = (Enemy) entity;
                break;
            }
        assert(e != null);
        e.process(1);
        return e;
    }

    /**
     * Test normal state enemy moving.
     */
    @Test
    void test1(){
        testLevel1 test = testLevel1.getInstance();
        Enemy e = enemyProcessing(test);
        assertTrue(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(4,4)
                || test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(3,3)
                || test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(4,2));
        System.out.println("Test 1 OK.");
    }

    /**
     * Test normal state enemy limited moving.
     */
    @Test
    void test2(){
        testLevel2 test = testLevel2.getInstance();
        Enemy e = enemyProcessing(test);
        assertTrue(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(4,4));
        System.out.println("Test 2 OK.");
    }

    /**
     * Test tracing state enemy moving.
     */
    @Test
    void test3(){
        testLevel3 test = testLevel3.getInstance();
        Enemy e = enemyProcessing(test);
        assertTrue(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(4,3));
        System.out.println("Test 3 OK.");
    }

    /**
     * Test tracing state enemy limited moving.
     */
    @Test
    void test4(){
        testLevel4 test = testLevel4.getInstance();
        Enemy e = enemyProcessing(test);
        assertTrue(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(3,1) || test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(5,1));
        System.out.println("Test 4 OK.");
    }

    /**
     * Test containsPlayer and containsUnmovableEntities method.
     */
    @Test
    void test5(){
        testLevel5 test = testLevel5.getInstance();

        assertTrue(Enemy.containsUnmovableEntities(test.getTileAt(2,7), false));
        assertTrue(Enemy.containsUnmovableEntities(test.getTileAt(4,3), false));
        assertTrue(Enemy.containsUnmovableEntities(test.getTileAt(4,4), true));
        System.out.println("Test 5 OK.");
    }

    /**
     * Test enemy trapped by another enemy
     */
    @Test
    void test6(){
        testLevel6 test = testLevel6.getInstance();
        Enemy e = enemyProcessing(test);
        assertTrue(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(4,4));
        System.out.println("Test 6 OK.");
    }

    /**
     * Test tracing state enemy limited by other enemies
     */
    @Test
    void test7(){
        testLevel7 test = testLevel7.getInstance();
        Enemy e = enemyProcessing(test);
        assertTrue(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(6,5));
        System.out.println("Test 7 OK.");
    }

    /**
     * Test normal state enemy anime logic
     */
    @Test
    void test8(){
        testLevel8 test = testLevel8.getInstance();
        Enemy e = enemyProcessing(test);
        for (int i = 0; i < 31; i++) e.process(0.05F);
        assertFalse(e.isLeft());
        for (int i = 0; i < 31; i++) e.process(0.005F);
        assertTrue(e.isLeft());
        System.out.println("Test 8 OK.");
    }

    /**
     * Test tracing state enemy anime logic
     */
    @Test
    void test9(){
        testLevel9 test = testLevel9.getInstance();
        Enemy e = enemyProcessing(test);
        for (int i = 0; i < 31; i++) e.process(0.005F);
        assertFalse(e.isLeft());
        for (int i = 0; i < 31; i++) e.process(0.05F);
        assertTrue(e.isLeft());
        System.out.println("Test 9 OK.");
    }

    /**
     * Test enemy state changing
     */
    @Test
    void test10(){
        testLevel10 test = testLevel10.getInstance();
        Entity[] entities = test.getEntities();
        Enemy e = null;
        for(Entity entity:entities)
            if(entity instanceof Enemy) {
                e = (Enemy) entity;
                break;
            }
        assert(e != null);
        Boolean previous = e.isTracing();
        e.process(1);
        e.process(1);
        assertFalse(e.isTracing() == previous);
        System.out.println("Test 10 OK.");
    }

    /**
     * Test enemy back to range logic
     */
    @Test
    void test11(){
        testLevel11 test = testLevel11.getInstance();
        Enemy e = enemyProcessing(test);
        assertTrue(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(7,5));
        System.out.println("Test 11 OK.");
    }

    /**
     * Test enemy catch the player
     */
    @Test
    void test12(){
        testLevel12 test = testLevel12.getInstance();
        Enemy e = enemyProcessing(test);
        test.lose();
        e.process(1);
        assertTrue(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(5,5));
        System.out.println("Test 12 OK.");
    }
}