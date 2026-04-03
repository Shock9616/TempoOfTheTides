package org.group13.game.logic.entities.player.playerState;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.Direction;
import org.group13.game.levels.Level;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.rewards.Reward;
import org.group13.game.logic.tiles.Tile;

/**
 * Encapsulates logic that has to do with the {@link Player} standing still.
 *
 * <p>This is the default state of the {@link Player}. From this state the {@link Player} can:
 * <ul>
 *     <li>attempt to make a move (transitioning to the {@link MoveState})</li>
 *     <li>trip if the attempting to move off the beat (transitioning to {@link TripState})</li>
 *     <li>take damage if standing on the same tile as a {@link Trap} (transitioning to {@link DamageState}</li>
 *     <li>be captured if an {@link Enemy} moves onto the same tile (transitioning to the {@link CaptureState})</li>
 *     <li>collect a {@link Reward} if one exists on the same tile</li>
 * </ul>
 * </p>
 */
public class IdleState extends PlayerState {
    private float waitBeatTime = 0;

    @Override
    public void enter(Player player) {
        Texture idleTexture = new Texture("textures/robber.png");
        Sprite idleSprite = new Sprite(idleTexture);
        player.setSprite(idleSprite);
    }

    @Override
    public void exit(Player player) {

    }

    @Override
    public void process(Player player, float delta) {
        // When player inputs a direction, attempt to move in that direction
        Direction d = player.getInputHandler().getInputDirection();
        Tile target = player.tileInDirection(d);

        boolean validMove = true;
        boolean tripped = player.didTrip();

        //if user haven't pressed any button
        if (target == player.currentTile()) {
            validMove = false;
        }

        if (target.containsInstanceOf(Barrier.class)) {
            validMove = false;
        }

        if (validMove && tripped) {
            player.changeState(new TripState());
        } else if (validMove) {
            player.changeState(new MoveState(target, player.currentTile()));
        }

        if (player.currentTile().containsInstanceOf(Enemy.class)) {
            player.changeState(new CaptureState());
        }

        if (player.currentTile().containsInstanceOf(Trap.class)) {
            Level l = Level.getCurrentLevel();
            if (waitBeatTime != 0) {
                if (waitBeatTime <= l.getMusicHandler().getBeatPeriod()) {
                    waitBeatTime += delta;
                } else {
                    waitBeatTime = 0;
                    player.changeState(new DamageState());
                }
                return;
            } else {
                waitBeatTime += delta;
            }
        }
    }
}
