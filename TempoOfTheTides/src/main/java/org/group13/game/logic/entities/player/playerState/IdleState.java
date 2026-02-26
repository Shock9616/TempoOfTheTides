package org.group13.game.logic.entities.player.playerState;

import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.rewards.Reward;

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

    }
}
