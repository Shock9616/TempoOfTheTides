package org.group13.game.logic.entities;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.Direction;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.tiles.Tile;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Random;

public class Enemy extends Entity {

    public Enemy(Sprite sprite, Position position, Level level){
        super(sprite, position, level);
    }
    /**
     * Called when an entity is done being loaded into the game.
     */
    @Override
    public void ready() {}

    /**
     * Called before every frame of the game. Contains all logic related to the entity such as movement, collision, etc.
     *
     * @param delta the amount of time that has passed since the last frame
     */
    @Override
    public void process(float delta) {
        Tile newTile = nextTile();
        Tile current = currentTile();
        if (newTile != null) {
            current.removeEntity(this);
            newTile.addEntity(this);
        }
        this.position = newTile.getPosition();
    }

    //helper functions: containsUnmovedEntities
    //check if the barriers, trap, or enemy on the tile
    public static boolean containsUnmovableEntities(Tile t){
        ArrayList<Entity> entities = t.getEntities();
        for(int i = 0; i < entities.size(); i++)
            if(entities.get(i) instanceof Barrier || entities.get(i) instanceof Trap || entities.get(i) instanceof Enemy)
                return false;
        return true;
    }

    //helper functions: containsPlayer
    //check if the player is on the tile
    public static boolean containsPlayer(Tile t){
        ArrayList<Entity> entities = t.getEntities();
        for(int i = 0; i < entities.size(); i++)
            if(entities.get(i) instanceof Player)
                return true;
        return false;
    }
    //helper class node
    //in order to reduce the elimination of algorithm
    private class node{

    }

    //helper functions:
    //get the steps from enemy to player
    private int getDistance(Tile endTile, Tile firstTile){
        Position pEnd = endTile.getPosition();

        //give the priority of searching direction
        Direction []searchingOrder = {null, null,  null, null};
        int x = pEnd.getTileX() - currentTile().getPosition().getTileX();
        int y = pEnd.getTileY() - currentTile().getPosition().getTileY();
        if(x > 0){
            if(y > 0){
                if(x > y) {
                    searchingOrder[0] = Direction.RIGHT;
                    searchingOrder[1] = Direction.DOWN;
                    searchingOrder[2] = Direction.UP;
                    searchingOrder[3] = Direction.LEFT;
                }else{
                    searchingOrder[1] = Direction.RIGHT;
                    searchingOrder[0] = Direction.DOWN;
                    searchingOrder[3] = Direction.UP;
                    searchingOrder[2] = Direction.LEFT;
                }
            }else{
                if(x > -y) {
                    searchingOrder[0] = Direction.RIGHT;
                    searchingOrder[2] = Direction.DOWN;
                    searchingOrder[1] = Direction.UP;
                    searchingOrder[3] = Direction.LEFT;
                }else{
                    searchingOrder[1] = Direction.RIGHT;
                    searchingOrder[3] = Direction.DOWN;
                    searchingOrder[0] = Direction.UP;
                    searchingOrder[2] = Direction.LEFT;
                }
            }
        }else{
            if(y > 0){
                if(-x > y) {
                    searchingOrder[3] = Direction.RIGHT;
                    searchingOrder[1] = Direction.DOWN;
                    searchingOrder[2] = Direction.UP;
                    searchingOrder[0] = Direction.LEFT;
                }else{
                    searchingOrder[2] = Direction.RIGHT;
                    searchingOrder[0] = Direction.DOWN;
                    searchingOrder[3] = Direction.UP;
                    searchingOrder[1] = Direction.LEFT;
                }
            }else{
                if(-x > -y) {
                    searchingOrder[3] = Direction.RIGHT;
                    searchingOrder[2] = Direction.DOWN;
                    searchingOrder[1] = Direction.UP;
                    searchingOrder[0] = Direction.LEFT;
                }else{
                    searchingOrder[2] = Direction.RIGHT;
                    searchingOrder[3] = Direction.DOWN;
                    searchingOrder[0] = Direction.UP;
                    searchingOrder[1] = Direction.LEFT;
                }
            }
        }

        //Use inverse BFS algorithm
        Deque<Tile> waitingNodes = new ArrayDeque<>();
        waitingNodes.push(endTile);
        Deque<Tile> current = new ArrayDeque<>();
        Deque<Tile> processedNodes = new ArrayDeque<>();
        boolean found = false;
        int length = 0;

        while(!waitingNodes.isEmpty()){
            current.addAll(waitingNodes);
            processedNodes.addAll(waitingNodes);
            waitingNodes.clear();

            while(!current.isEmpty()){
                Tile currentTile = current.pop();
                Tile tNext;
                for(Direction dir : searchingOrder){
                    switch (dir){
                        case Direction.RIGHT:
                            tNext = this.level.getTileAt(currentTile.getPosition().getTileX() + 1, currentTile.getPosition().getTileY());
                            if(tNext == null) break;
                            if(processedNodes.contains(tNext)) break;
                            if(containsPlayer(tNext)){
                                found = true;
                                firstTile = currentTile;
                                break;
                            }
                            if(!containsUnmovableEntities(tNext)) waitingNodes.push(tNext);
                            break;

                        case Direction.LEFT:
                            tNext = this.level.getTileAt(currentTile.getPosition().getTileX() - 1, currentTile.getPosition().getTileY());
                            if(tNext == null) break;
                            if(processedNodes.contains(tNext)) break;
                            if(containsPlayer(tNext)){
                                found = true;
                                firstTile = currentTile;
                                break;
                            }
                            if(!containsUnmovableEntities(tNext)) waitingNodes.push(tNext);
                            break;

                        case Direction.UP:
                            tNext = this.level.getTileAt(currentTile.getPosition().getTileX(), currentTile.getPosition().getTileY() - 1);
                            if(tNext == null) break;
                            if(processedNodes.contains(tNext)) break;
                            if(containsPlayer(tNext)){
                                found = true;
                                firstTile = currentTile;
                                break;
                            }
                            if(!containsUnmovableEntities(tNext)) waitingNodes.push(tNext);
                            break;

                        case Direction.DOWN:
                        default:
                            tNext = this.level.getTileAt(currentTile.getPosition().getTileX(), currentTile.getPosition().getTileY() + 1);
                            if(tNext == null) break;
                            if(processedNodes.contains(tNext)) break;
                            if(containsPlayer(tNext)){
                                found = true;
                                firstTile = currentTile;
                                break;
                            }
                            if(!containsUnmovableEntities(tNext)) waitingNodes.push(tNext);
                            break;
                    }

                    if(found) break;
                }
            }

            length++;
            if(found) break;
        }

        if(length == 0){
            firstTile = null;
            return 0;
        }

        if(!found) throw new RuntimeException("wrong map design");

        return length;
    }

    /**
     * Called to find which tile enemy will move to
     *
     * @return      return the tile enemy will move to
     */
    private Tile nextTile() {
        //compare p.position and enemy position
        Entity []entities = this.level.getEntities();

        //get player
        Player p = null;
        for(Entity entity : entities)
            if(entity instanceof Player){
                p = (Player)entity;
                break;
            }

        //check which directions can move into (no barriers and traps)
        //orger: right, up, left, down, total
        int[] enableDir = {0, 0, 0, 0, 0};

        //check if the barriers, trap, or enemy on the tile
        //right tile
        Tile tNext = this.level.getTileAt(this.position.getTileX() + 1, this.position.getTileY());
        if(tNext != null && !containsUnmovableEntities(tNext)) {enableDir[0] = 1; enableDir[4]++;}

        //up tile
        tNext = this.level.getTileAt(this.position.getTileX(), this.position.getTileY() - 1);
        if(tNext != null && !containsUnmovableEntities(tNext)) {enableDir[1] = 1; enableDir[4]++;}

        //left tile
        tNext = this.level.getTileAt(this.position.getTileX() - 1, this.position.getTileY());
        if(tNext != null && !containsUnmovableEntities(tNext)) {enableDir[2] = 1; enableDir[4]++;}

        //down tile
        tNext = this.level.getTileAt(this.position.getTileX(), this.position.getTileY() + 1);
        if(tNext != null && !containsUnmovableEntities(tNext)) {enableDir[3] = 1; enableDir[4]++;}

        //check movable
        if(enableDir[4] == 0) return this.currentTile();

        //get distance
        Tile playerTile = p.currentTile();
        Tile firstTileInPath = null;
        int distance = getDistance(playerTile, firstTileInPath);
        assert(distance > 0);

        //check whether the distance reach the tracing point or not
        if(distance > this.level.getTraceDistance()) {
            //if it's far away
            //random pick
            Random rand = new Random();
            int dir = rand.nextInt(enableDir[4]);
            int count = 0, i = 0;

            //get the exact direction
            while (i < 4 && count < dir) {
                if (enableDir[i] == 1) count++;
                i++;
            }

            Tile nextT = null;
            switch (--i) {
                case 0:
                    nextT = this.level.getTileAt(this.position.getTileX() + 1, this.position.getTileY());
                    return nextT;
                case 1:
                    nextT = this.level.getTileAt(this.position.getTileX(), this.position.getTileY() - 1);
                    return nextT;
                case 2:
                    nextT = this.level.getTileAt(this.position.getTileX() + 1, this.position.getTileY());
                    return nextT;
                case 3:
                    nextT = this.level.getTileAt(this.position.getTileX() + 1, this.position.getTileY());
                    return nextT;
                default:
                    return nextT;
            }
        }else{
            //if it's close
            return firstTileInPath;
        }
    }
}
