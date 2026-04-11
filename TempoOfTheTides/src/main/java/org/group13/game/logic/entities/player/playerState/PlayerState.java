package org.group13.game.logic.entities.player.playerState;

import org.group13.game.logic.entities.player.Player;

/**
 * Abstract base class for a {@link Player} state.
 *
 * <p>Player states encapsulate all logic that has to do with that state. For example, {@link MoveState} contains all
 * logic related to moving the player, detecting collisions, etc.</p>
 */
public abstract class PlayerState {
    /**
     * Create new PlayerState
     */
    public PlayerState() {
    }

    /**
     * Called when the state is entered
     *
     * <p>Used to set up animations and other things related to a {@link Player}'s state</p>
     *
     * @param player the {@link Player} to be acted upon in this state
     */
    public abstract void enter(Player player);

    /**
     * Called when the state is exited
     *
     * <p>Used to stop playing animations and tear down other things related to a {@link Player}'s state</p>
     *
     * @param player the {@link Player} who was acted upon in this state
     */
    public abstract void exit(Player player);

    /**
     * Handle all logic related to this state
     *
     * <p>Called in the {@link Player}'s own {@code process()} method, meaning that it's called every frame while this
     * state is active</p>
     *
     * @param player the {@link Player} to be acted upon in this state
     * @param delta  the amount of time that has passed since the last frame
     */
    public abstract void process(Player player, float delta);
}
