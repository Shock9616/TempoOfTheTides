package org.group13.game.logic.entities.player.playerState;

import org.group13.game.Direction;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Entity;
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
 *     <li>be captured if an {@link Enemy} moves onto the same tile (transitioning to the {@link CaptureState})</li>
 *     <li>collect a {@link Reward} if one exists on the same tile</li>
 * </ul>
 * </p>
 */
public class IdleState extends PlayerState {
    @Override
    public void enter(Player player) {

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

        // Check if the target tile has a barrier on it
        for (Entity e : target.getEntities()) {
            if (e instanceof Barrier) {
                validMove = false;
                break;
            }
        }

        // Check if the player tried to move off the beat of the music
        // TODO: Check if player tripped

        if (validMove && !tripped) {
            // Player successfully moved onto a tile with no barrier
            player.changeState(new MoveState(target, player.currentTile()));
        } else if (validMove && tripped) {
            // Player tripped while moving onto a tile with no barrier
            player.changeState(new TripState());
        }

        // Check for other entities on the current tile
        for (Entity e : player.currentTile().getEntities()) {
            if (e instanceof Enemy) {
                // If an enemy is on the same tile as the player, get captured (game over)
                player.changeState(new CaptureState());
            } else if (e instanceof Reward r) {
                // If a reward is on the same tile as the player, collect reward
                r.collect();
            }
        }
    }
}
