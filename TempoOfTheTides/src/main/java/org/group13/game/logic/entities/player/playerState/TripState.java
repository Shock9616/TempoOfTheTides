package org.group13.game.logic.entities.player.playerState;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.entities.Enemy;

/**
 * Encapsulates logic that has to do with the {@link Player} tripping (moving off the beat)
 *
 * <p>Tripping causes the player to be stuck on the tile for a few beats while getting back up. During this time, they
 * can:
 * <ul>
 *     <li>be captured if an {@link Enemy} moves onto the tile (transitioning to the {@link CaptureState})</li>
 *     <li>return to idling after the trip animation finishes (transitioning back to the {@link IdleState})</li>
 * </ul>
 * </p>
 */
public class TripState extends PlayerState {
    @Override
    public void enter(Player player) {
        Texture tripTexture = new Texture("textures/robber.png"); // TODO: Update texture for TripState
        Sprite tripSprite = new Sprite(tripTexture);
        player.setSprite(tripSprite);
    }

    @Override
    public void exit(Player player) {

    }

    @Override
    public void process(Player player, float delta) {
        System.out.println("Tripped");
        player.changeState(new IdleState());
    }
}
