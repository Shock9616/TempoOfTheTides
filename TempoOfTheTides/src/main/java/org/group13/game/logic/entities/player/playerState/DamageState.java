package org.group13.game.logic.entities.player.playerState;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.tiles.Tile;

/**
 * Encapsulates logic that has to do with the {@link Player} taking damage.
 *
 * <p>Upon taking damage, the score is reduced and one of the following happens:
 * <ul>
 *     <li>If the score is still > 0, the player is transitioned back into the {@link MoveState} to be moved back to the
 *     previous tile</li>
 *     <li>If the score is <= 0, the player loses so they are transitioned to the {@link CaptureState} to handle game
 *     over logic</li>
 * </ul>
 * </p>
 */
public class DamageState extends PlayerState {
    private final Tile target;
    private float waitBeatTime;

    /**
     * Construct a new damage state that damages the {@link Player} and moves then back to the target {@link Tile}
     *
     * @param target the {@link Tile} to move the {@link Player} back to
     */
    public DamageState(Tile target) {
        this.target = target;
        waitBeatTime = 0;
    }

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
        Level l = Level.getCurrentLevel();
        if (waitBeatTime != 0) {
            if (waitBeatTime <= 2 * (60.0 / l.getMusicHandler().getBpm()))
                waitBeatTime += delta;
            else {
                waitBeatTime = 0;
                player.changeState(new MoveState(this.target, player.currentTile()));
            }
            return;
        }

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
        player.getLevel().setScore(score);

        if (score <= 0) {
            // If score <= 0 the player loses
            player.changeState(new CaptureState());
        } else {
            // Otherwise, now that damage has been dealt, move player back to the previous tile after a short delay
            waitBeatTime += delta;
        }
    }
}