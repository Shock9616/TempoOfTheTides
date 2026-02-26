package org.group13.game.logic.entities.player.playerState;

import org.group13.game.logic.entities.player.Player;

/**
 * Encapsulates logic that has to do with the {@link Player} taking damage.
 *
 * <p>Upon taking damage, the score is reduced and the {@link Player} is moved back to the previous tile. Afterwards,
 * they are transitioned back to the {@link IdleState}.</p>
 */
public class DamageState extends PlayerState {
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
