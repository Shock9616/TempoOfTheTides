package org.group13.game.logic.entities.player.playerState;

import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.tiles.Tile;

/**
 * Encapsulates logic that has to do with the {@link Player} taking damage.
 *
 * <p>Upon taking damage, the score is reduced and the {@link Player} is moved back to the previous tile. Afterwards,
 * they are transitioned back to the {@link IdleState}.</p>
 */
public class DamageState extends PlayerState {
    private final Tile target;

    /**
     * Construct a new damage state that damages the {@link Player} and moves then back to the target {@link Tile}
     *
     * @param target the {@link Tile} to move the {@link Player} back to
     */
    public DamageState(Tile target) {
        this.target = target;
    }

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
