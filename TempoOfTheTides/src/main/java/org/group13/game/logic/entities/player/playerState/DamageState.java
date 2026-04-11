package org.group13.game.logic.entities.player.playerState;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;

/**
 * Encapsulates logic that has to do with the {@link Player} taking damage.
 *
 * <p>Upon taking damage, the score is reduced and one of the following happens:
 * <ul>
 *     <li>If the score is still greater than 0, the player is transitioned back into the {@link IdleState} to attempt
 *     to move off of the tile</li>
 *     <li>If the score is less than or equal to 0, the player loses so they are transitioned to the {@link CaptureState} to handle game over logic</li>
 * </ul>
 */
public class DamageState extends PlayerState {
    /**
     * Create new DamageState
     */
    public DamageState() {}

    @Override
    public void enter(Player player) {
        Texture damageTexture = new Texture("textures/robber.png"); // TODO: Update texture for DamageState
        Sprite damageSprite = new Sprite(damageTexture);
        player.setSprite(damageSprite);
    }

    @Override
    public void exit(Player player) {

    }

    @Override
    public void process(Player player, float delta) {
        Trap trap = null;

        for (Entity e : player.currentTile().getEntities()) {
            if (e instanceof Trap t) {
                trap = t;
                break;
            }
        }
        assert trap != null; // We know that there is a trap on this tile since we're in this state

        int score = player.getLevel().getScore();
        score -= trap.dealDamage();
        player.getLevel().setScore(score);

        if (score <= 0) {
            // If score <= 0 the player loses
            player.changeState(new CaptureState());
        } else {
            // Otherwise, now that damage has been dealt, go back to idle state so that the player can attempt to move off of the trap
            player.changeState(new IdleState());
        }
    }
}