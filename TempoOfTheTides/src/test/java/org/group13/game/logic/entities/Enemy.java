package org.group13.game.logic.entities;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessFiles;
import com.badlogic.gdx.graphics.GL20;
import org.group13.game.testLevels.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;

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
     * Test normal state enemy moving.
     */
    @Test
    void test1(){
        testLevel1 test = testLevel1.getInstance();
        Entity[] entities = test.getEntities();
        Enemy e = null;
        for(Entity entity:entities)
            if(entity instanceof Enemy) {
                e = (Enemy) entity;
                break;
            }
        assert(e != null);
        e.process(1);
        e.process(1);
        if(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(3,4) || test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(4,3)){
            System.out.println("Test 1 OK.");
        }else{
            System.out.println("Test 1 FAILED.  Enemy at: (" + e.getPosition().getX() + ", " + e.getPosition().getY() + ")");
        }
    }

    /**
     * Test normal state enemy limited moving.
     */
    @Test
    void test2(){
        testLevel2 test = testLevel2.getInstance();
        Entity[] entities = test.getEntities();
        Enemy e = null;
        for(Entity entity:entities)
            if(entity instanceof Enemy) {
                e = (Enemy) entity;
                break;
            }
        assert(e != null);
        e.process(1);
        e.process(1);
        if(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(4,4)){
            System.out.println("Test 2 OK.");
        }else{
            System.out.println("Test 2 FAILED.  Enemy at: (" + e.getPosition().getX() + ", " + e.getPosition().getY() + ")");
        }
    }

    /**
     * Test tracing state enemy moving.
     */
    @Test
    void test3(){
        testLevel3 test = testLevel3.getInstance();
        Entity[] entities = test.getEntities();
        Enemy e = null;
        for(Entity entity:entities)
            if(entity instanceof Enemy) {
                e = (Enemy) entity;
                break;
            }
        assert(e != null);
        e.process(1);
        e.process(1);
        if(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(4,3)){
            System.out.println("Test 3 OK.");
        }else{
            System.out.println("Test 3 FAILED. Enemy at: (" + e.getPosition().getX() + ", " + e.getPosition().getY() + ")");
        }
    }

    /**
     * Test tracing state enemy limited moving.
     */
    @Test
    void test4(){
        testLevel4 test = testLevel4.getInstance();
        Entity[] entities = test.getEntities();
        Enemy e = null;
        for(Entity entity:entities)
            if(entity instanceof Enemy) {
                e = (Enemy) entity;
                break;
            }
        assert(e != null);
        e.process(1);
        e.process(1);
        if(test.getTileAt(e.getPosition().getX(),e.getPosition().getY()) == test.getTileAt(3,4)){
            System.out.println("Test 4 OK.");
        }else{
            System.out.println("Test 4 FAILED. Enemy at: (" + e.getPosition().getX() + ", " + e.getPosition().getY() + ")");
        }
    }

    /**
     * Test containsPlayer and containsUnmovableEntities method.
     */
    @Test
    void test5(){
        testLevel5 test = testLevel5.getInstance();

        if(Enemy.containsPlayer(test.getTileAt(4,5))) System.out.println("Test 5 Player OK.");
        else System.out.println("Test 5 Player FAILED.");

        if(Enemy.containsUnmovableEntities(test.getTileAt(2,7), false)) System.out.println("Test 5 Trap OK.");
        else System.out.println("Test 5 Trap FAILED.");

        if(Enemy.containsUnmovableEntities(test.getTileAt(4,3), false)) System.out.println("Test 5 Barrier OK.");
        else System.out.println("Test 5 Barrier FAILED.");

        if(Enemy.containsUnmovableEntities(test.getTileAt(4,4), true)) System.out.println("Test 5 Enemy OK.");
        else System.out.println("Test 5 Enemy FAILED.");
    }
}