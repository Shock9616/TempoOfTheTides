package org.group13.game.logic.entities.player.playerState;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;

/**
 * Encapsulates logic that has to do with the {@link Player} tripping (moving off the beat)
 *
 * <p>Tripping causes the player to be stuck on the tile for a beat while getting back up. During this time, they can:
 * <ul>
 *     <li>be captured if an {@link Enemy} moves onto the tile (transitioning to the {@link CaptureState})</li>
 *     <li>take damage if they attempted to move off of a {@link Trap} (transitioning to the {@link DamageState}</li>
 *     <li>return to idling after the trip animation finishes (transitioning back to the {@link IdleState})</li>
 * </ul>
 * </p>
 */
public class TripState extends PlayerState {
    private boolean alreadyTripped = false;
    private float tripTimer;

    @Override
    public void enter(Player player) {
        Texture tripTexture = new Texture("textures/robber.png"); // TODO: Update texture for TripState
        Sprite tripSprite = new Sprite(tripTexture);
        player.setSprite(tripSprite);

        this.tripTimer = (float) (60.0 / player.getLevel().getMusicHandler().getBpm());
    }

    @Override
    public void exit(Player player) {

    }

    @Override
    public void process(Player player, float delta) {
        if (!this.alreadyTripped) {
            System.out.println("Tripped");
            this.alreadyTripped = true;
        }

        // If the player tripped while attempting to move off of a trap, they take damage again
        for (Entity e : player.currentTile().getEntities()) {
            if (e instanceof Trap) {
                player.changeState(new DamageState());
            }
        }

        this.tripTimer -= delta;

        if (this.tripTimer > 0) {
            return;
        }

        player.changeState(new IdleState());
    }
}
