package org.group13.game.logic.entities.player.playerState;

import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.tiles.Tile;

/**
 * Encapsulates logic that has to do with the {@link Player} taking damage.
 *
 * <p>Upon taking damage, the score is reduced and the {@link Player} is moved back to the previous tile. Afterward,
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
        Trap trap = null;

        for (Entity e : player.currentTile().getEntities()) {
            if (e instanceof Trap) {
                trap = (Trap) e;
                break;
            }
        }
        assert trap != null; // We know that there is a trap on this tile since we're in this state

        int score = player.getLevel().getScore();
        score -= trap.dealDamage();
        // TODO: Send score update back to level

        if (score <= 0) {
            // If score <= 0 the player loses
            player.changeState(new CaptureState());
        } else {
            // Otherwise, now that damage has been dealt, move player back to the previous tile after a short delay
            // TODO: Wait a couple beats before moving back
            player.changeState(new MoveState(this.target, player.currentTile()));
        }
    }
}