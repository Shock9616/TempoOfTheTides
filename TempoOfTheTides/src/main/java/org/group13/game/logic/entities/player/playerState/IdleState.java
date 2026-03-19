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
import org.group13.game.music.NotPlayingException;

import java.time.Instant;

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
        boolean tripped = false;

        //if user haven't pressed any button
        if (target == player.currentTile()) validMove = false;

        // Check if the target tile has a barrier on it
        for (Entity e : target.getEntities()) {
            if (e instanceof Barrier) {
                validMove = false;
                break;
            }
        }

        // Check if the player tried to move off the beat of the music
        try {
            double offBeatBy = player.getLevel().getMusicHandler().offBeatBy(Instant.now());
            if (d != Direction.NONE && offBeatBy > 0.4) {
                tripped = true;
            }
        } catch (NotPlayingException e) {
            System.out.println(e.getMessage());
            return;
        }

        if (validMove && tripped) {
            // Player tripped while moving onto a tile with no barrier
            player.changeState(new TripState());
        } else if (validMove) {
            // Player successfully moved onto a tile with no barrier
            player.changeState(new MoveState(target, player.currentTile()));
        }

        // Check for other entities on the current tile
        for (Entity e : player.currentTile().getEntities()) {
            if (e instanceof Enemy) {
                // If an enemy is on the same tile as the player, get captured (game over)
                player.changeState(new CaptureState());

            } else if (e instanceof Trap) {
                // If the player is on the same tile as a trap, take damage every beat
                Level l = Level.getCurrentLevel();
                if (waitBeatTime != 0) {
                    if (waitBeatTime <= 60.0 / l.getMusicHandler().getBpm()) {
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
}
