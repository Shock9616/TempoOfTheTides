package org.group13.game.logic.entities;

import com.badlogic.gdx.graphics.Texture;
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
    //this variable store the time start from last movement
    private float moveTime;
    //this variable store the state of enemy (random move or tracing the player
    private boolean tracing;
    //this variable store the range of randomly moving
    private final Position rangeStartPos;
    private final Position rangeEndPos;
    //this variable store the target for enemy to find the path back to range
    //it should be a movable tile
    private final Tile midTile;
    //this variable is for the anime counter
    private int animeCounter;
    //this variable is to store the current picture state
    private boolean left;

    /**
     * Construct a new enemy and place it on the {@link Tile} at the provided {@link Position}.
     *
     * @param position      the {@link Position} the new entity should be placed
     * @param level         the {@link Level} the new entity should be placed
     * @param rangeStartPos the {@link Position} the position of left up corner of enemy movable range
     * @param rangeEndPos   the {@link Position} the position of right down corner of enemy movable range
     * @param midTile       the {@link Tile} the tile that used for enemy to move back to the range
     */
    public Enemy(Position position, Level level, Position rangeStartPos, Position rangeEndPos, Tile midTile) {
        Sprite enemy_sprite = new Sprite(new Texture("textures/piratelegup1.png"));
        super(enemy_sprite, position, level);
        moveTime = 0;
        tracing = false;
        this.rangeStartPos = rangeStartPos;
        this.rangeEndPos = rangeEndPos;
        this.midTile = midTile;
        this.animeCounter = 0;
        this.left = true;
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
        boolean switch_check = this.tracing;
        Level l = Level.getCurrentLevel();

        if(l.isLost() || l.isWon()) return;
        if (this.moveTime < (60.0 / l.getMusicHandler().getBpm())) this.moveTime += delta;
        else {
            Tile newTile = nextTile();
            Tile current = currentTile();
            current.removeEntity(this);
            newTile.addEntity(this);
            this.position = newTile.getPosition();
            this.moveTime = 0;
        }

        if(switch_check != this.tracing){
            animeCounter = 0;
            if(this.tracing){
                this.setSprite(new Sprite(new Texture("textures/madpiratelegup2.png")));
                this.left = true;
            }
            else this.setSprite(new Sprite(new Texture("textures/piratelegup1.png")));
        }else{
            if(animeCounter < 30) animeCounter++;
            else{
                if(this.tracing) {
                    if (this.left){
                        this.setSprite(new Sprite(new Texture("textures/madpiratelegup1.png")));
                        this.left = false;
                    }else{
                        this.setSprite(new Sprite(new Texture("textures/madpiratelegup2.png")));
                        this.left = true;
                    }
                }else{
                    if (this.left){
                        this.setSprite(new Sprite(new Texture("textures/piratelegup2.png")));
                        this.left = false;
                    }else{
                        this.setSprite(new Sprite(new Texture("textures/piratelegup1.png")));
                        this.left = true;
                    }
                }
                this.animeCounter = 0;
            }
        }

    }

    /**
     * This is a private helper record to package the returned value of getDistance function.
     */
    private record storeSearchResult(int distance, Tile firstTile){}

    /**
     * This is a global accessible helper function to find whether the barriers, traps, or enemies are on the tile or not.
     *
     * @param t The searched tile
     * @param checkEnemy To know whether this function should check the enemy
     * @return  If those entities exist, return true. If not, return false.
     */
    public static boolean containsUnmovableEntities(Tile t, boolean checkEnemy){
        if(checkEnemy) {
            ArrayList<Entity> entities = t.getEntities();
            for (Entity entity : entities)
                if (entity instanceof Barrier || entity instanceof Trap || entity instanceof Enemy)
                    return true;
            return false;
        }else{
            ArrayList<Entity> entities = t.getEntities();
            for (Entity entity : entities)
                if (entity instanceof Barrier || entity instanceof Trap)
                    return true;
            return false;
        }
    }

    /**
     * This is a global accessible helper function to find whether the player is on the tile or not.
     *
     * @param t The searched tile
     * @return  If the player exists, return true. If not, return false.
     */
    public static boolean containsPlayer(Tile t){
        ArrayList<Entity> entities = t.getEntities();
        for (Entity entity : entities)
            if (entity instanceof Player)
                return true;
        return false;
    }

    /**
     * This is a helper function to find the distance from enemy to player.
     *
     * @param endTile   The tile where the player is
     * @return          The shortest distance between enemy and player and the tile enemy move to
     */
    private storeSearchResult getDistance(Tile endTile){
        Level l = Level.getCurrentLevel();
        //give the priority of moving direction
        Direction []searchingOrder = {null, null,  null, null};
        int x = endTile.getPosition().getX() - currentTile().getPosition().getX();
        int y = endTile.getPosition().getY() - currentTile().getPosition().getY();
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

        //Use inverse BFS algorithm: from endTile to startTile
        Tile firstTile = null; //Create firstTile to store the nextTile enemy should move to
        Deque<Tile> waitingNodes = new ArrayDeque<>();
        waitingNodes.push(endTile);
        Deque<Tile> current = new ArrayDeque<>();
        boolean[][] checked = new boolean[l.getWidth()][l.getHeight()]; //Create the check map to improve the efficiency of checking the tiles searched or not
        checked[endTile.getPosition().getX()][endTile.getPosition().getY()] = true;
        boolean found = false;
        int length = 0;

        while(!waitingNodes.isEmpty()){
            current.addAll(waitingNodes);
            waitingNodes.clear();

            while(!current.isEmpty()){
                Tile currentTile = current.pop();
                Tile tNext;
                for(int i = searchingOrder.length - 1; i >= 0; i--){
                    switch (searchingOrder[i]){
                        case Direction.RIGHT:
                            tNext = l.getTileAt(currentTile.getPosition().getX() + 1, currentTile.getPosition().getY());
                            //if out of bound
                            if(tNext == null) break;
                            //if searched
                            if(checked[tNext.getPosition().getX()][tNext.getPosition().getY()]) break;
                            //if found
                            if(tNext.containEntity(this)){
                                found = true;
                                //Because the path does not check the enemy, we should avoid the nextTile contains enemy.
                                if(!containsUnmovableEntities(currentTile, true))
                                    firstTile = currentTile;
                                break;
                            }
                            //if not found, add to the path
                            //We should not take enemies as barriers on the path
                            if(!containsUnmovableEntities(tNext, false)) {
                                waitingNodes.push(tNext);
                                checked[tNext.getPosition().getX()][tNext.getPosition().getY()] = true;
                            }
                            break;

                        case Direction.LEFT:
                            tNext = l.getTileAt(currentTile.getPosition().getX() - 1, currentTile.getPosition().getY());
                            if(tNext == null) break;
                            if(checked[tNext.getPosition().getX()][tNext.getPosition().getY()]) break;
                            if(tNext.containEntity(this)){
                                found = true;
                                if(!containsUnmovableEntities(currentTile, true))
                                    firstTile = currentTile;
                                break;
                            }
                            if(!containsUnmovableEntities(tNext, false)) {
                                waitingNodes.push(tNext);
                                checked[tNext.getPosition().getX()][tNext.getPosition().getY()] = true;
                            }
                            break;

                        case Direction.UP:
                            tNext =l.getTileAt(currentTile.getPosition().getX(), currentTile.getPosition().getY() - 1);
                            if(tNext == null) break;
                            if(checked[tNext.getPosition().getX()][tNext.getPosition().getY()]) break;
                            if(tNext.containEntity(this)){
                                found = true;
                                if(!containsUnmovableEntities(currentTile, true))
                                    firstTile = currentTile;
                                break;
                            }
                            if(!containsUnmovableEntities(tNext, false)){
                                waitingNodes.push(tNext);
                                checked[tNext.getPosition().getX()][tNext.getPosition().getY()] = true;
                            }
                            break;

                        case Direction.DOWN:
                        default:
                            tNext = l.getTileAt(currentTile.getPosition().getX(), currentTile.getPosition().getY() + 1);
                            if(tNext == null) break;
                            if(checked[tNext.getPosition().getX()][tNext.getPosition().getY()]) break;
                            if(tNext.containEntity(this)){
                                found = true;
                                if(!containsUnmovableEntities(currentTile, true))
                                    firstTile = currentTile;
                                break;
                            }
                            if(!containsUnmovableEntities(tNext, false)){
                                waitingNodes.push(tNext);
                                checked[tNext.getPosition().getX()][tNext.getPosition().getY()] = true;
                            }
                            break;
                    }

                    if(found) break;
                }
            }

            length++;
            if(found) break;
        }

        if(!found) throw new RuntimeException("Wrong map design. Enemy is blocked.");

        //If the nextTile on the path contains enemy
        if(firstTile == null){
            Tile tNext;
            //add 1 step
            for(Direction dir : searchingOrder) {
                switch (dir) {
                    case Direction.RIGHT:
                        tNext =l.getTileAt(currentTile().getPosition().getX() + 1, currentTile().getPosition().getY());
                        if(tNext != null && checked[this.position.getX() + 1][this.position.getY()] && !containsUnmovableEntities(tNext, true))  return new storeSearchResult(length, l.getTileAt(this.position.getX() + 1, this.position.getY()));
                        break;

                    case Direction.LEFT:
                        tNext = l.getTileAt(currentTile().getPosition().getX() - 1, currentTile().getPosition().getY());
                        if(tNext != null && checked[this.position.getX() - 1][this.position.getY()] && !containsUnmovableEntities(tNext, true)) return new storeSearchResult(length, l.getTileAt(this.position.getX() - 1, this.position.getY()));
                        break;

                    case Direction.UP:
                        tNext = l.getTileAt(currentTile().getPosition().getX(), currentTile().getPosition().getY() - 1);
                        if(tNext != null && checked[this.position.getX()][this.position.getY() - 1] && !containsUnmovableEntities(tNext, true))  return new storeSearchResult(length, l.getTileAt(this.position.getX(), this.position.getY() - 1));
                        break;

                    case Direction.DOWN:
                    default:
                        tNext = l.getTileAt(currentTile().getPosition().getX(), currentTile().getPosition().getY() + 1);
                        if(tNext != null && checked[this.position.getX()][this.position.getY() + 1] && !containsUnmovableEntities(tNext, true))  return new storeSearchResult(length, l.getTileAt(this.position.getX(), this.position.getY() + 1));
                        break;
                }
            }

            //If it should add more than 1 step, check which direction is movable in priority of moving direction
            for(Direction dir : searchingOrder) {
                switch (dir) {
                    case Direction.RIGHT:
                        tNext = l.getTileAt(currentTile().getPosition().getX() + 1, currentTile().getPosition().getY());
                        if(tNext != null && !containsUnmovableEntities(tNext, true))  return new storeSearchResult(length, l.getTileAt(this.position.getX() + 1, this.position.getY()));
                        break;

                    case Direction.LEFT:
                        tNext = l.getTileAt(currentTile().getPosition().getX() - 1, currentTile().getPosition().getY());
                        if(tNext != null && !containsUnmovableEntities(tNext, true)) return new storeSearchResult(length, l.getTileAt(this.position.getX() - 1, this.position.getY()));
                        break;

                    case Direction.UP:
                        tNext = l.getTileAt(currentTile().getPosition().getX(), currentTile().getPosition().getY() - 1);
                        if(tNext != null && !containsUnmovableEntities(tNext, true))  return new storeSearchResult(length, l.getTileAt(this.position.getX(), this.position.getY() - 1));
                        break;

                    case Direction.DOWN:
                    default:
                        tNext = l.getTileAt(currentTile().getPosition().getX(), currentTile().getPosition().getY() + 1);
                        if(tNext != null && !containsUnmovableEntities(tNext, true))  return new storeSearchResult(length,l.getTileAt(this.position.getX(), this.position.getY() + 1));
                        break;
                }
            }
        }

        return new storeSearchResult(length, firstTile);
    }

    /**
     * Called to find whether the position is in the enemy movable range
     *
     * @return      return true if the position is in the range, otherwise return false
     */
    private boolean isInside(Position pos){
        return pos.getX() <= this.rangeEndPos.getX() && pos.getX() >= this.rangeStartPos.getX()
                && pos.getY() <= this.rangeEndPos.getY() && pos.getY() >= this.rangeStartPos.getY();
    }

    /**
     * Called to find which tile enemy will move to
     *
     * @return      return the tile enemy will move to
     */
    private Tile nextTile() {
        //compare p.position and enemy position
        Level l = Level.getCurrentLevel();
        Entity []entities = l.getEntities();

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
        if(isInside(this.position)) {

            //check if the barriers, trap, or enemy on the tile
            //right tile
            Tile tNext = l.getTileAt(this.position.getX() + 1, this.position.getY());
            if (tNext != null && !containsUnmovableEntities(tNext, true) && isInside(tNext.getPosition())) {
                enableDir[0] = 1;
                enableDir[4]++;
            }

            //up tile
            tNext = l.getTileAt(this.position.getX(), this.position.getY() - 1);
            if (tNext != null && !containsUnmovableEntities(tNext, true) && isInside(tNext.getPosition())) {
                enableDir[1] = 1;
                enableDir[4]++;
            }

            //left tile
            tNext = l.getTileAt(this.position.getX() - 1, this.position.getY());
            if (tNext != null && !containsUnmovableEntities(tNext, true) && isInside(tNext.getPosition())) {
                enableDir[2] = 1;
                enableDir[4]++;
            }

            //down tile
            tNext = l.getTileAt(this.position.getX(), this.position.getY() + 1);
            if (tNext != null && !containsUnmovableEntities(tNext, true) && isInside(tNext.getPosition())) {
                enableDir[3] = 1;
                enableDir[4]++;
            }
        }else{
            storeSearchResult result = getDistance(midTile);
            if(result.firstTile == l.getTileAt(this.position.getX() + 1, this.position.getY())) enableDir[0] = 1;
            else if(result.firstTile == l.getTileAt(this.position.getX(), this.position.getY() - 1)) enableDir[1] = 1;
            else if(result.firstTile == l.getTileAt(this.position.getX() - 1, this.position.getY())) enableDir[2] = 1;
            else if(result.firstTile == l.getTileAt(this.position.getX(), this.position.getY() + 1)) enableDir[3] = 1;
            else throw new RuntimeException("Wrong map design. Enemy is blocked.");
            enableDir[4] = 1;
        }

        //check movable
        if(enableDir[4] == 0) return this.currentTile();

        //get distance if the virtual distance is smaller or equal to the setting of trace distance
        Tile playerTile = p.currentTile();
        storeSearchResult result = null;
        if(l.getDistance(this.position, p.getPosition()) <= l.getTraceDistance()) result = getDistance(playerTile);

        //check whether the distance reach the tracing point or not
        if(result == null || result.distance > l.getTraceDistance()) {
            //if it's far away, not tracing
            this.tracing = false;
            //random pick
            Random rand = new Random();
            int dir = rand.nextInt(enableDir[4]);
            int count = 0, i = 0;

            //get the exact direction
            while (i < 4 && count <= dir) {
                if (enableDir[i] == 1) count++;
                i++;
            }

            switch (--i) {
                case 0:
                    return l.getTileAt(this.position.getX() + 1, this.position.getY());
                case 1:
                    return l.getTileAt(this.position.getX(), this.position.getY() - 1);
                case 2:
                    return l.getTileAt(this.position.getX() - 1, this.position.getY());
                case 3:
                default:
                    return l.getTileAt(this.position.getX(), this.position.getY() + 1);
            }
        }else{
            //if it's close, is tracing
            this.tracing = true;
            return result.firstTile;
        }
    }

    /**
     * Test used method.
     *
     * @return  left value
     */
    public Boolean isLeft(){ return this.left;}

    /**
     * Test used method.
     *
     * @return  tracing value
     */
    public Boolean isTracing(){ return this.tracing;}
}
