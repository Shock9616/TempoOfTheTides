package org.group13.game.logic.entities.player.playerState;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.logic.entities.player.Player;

/**
 * Encapsulates logic that has to do with the {@link Player} being captured (losing the game).
 */
public class CaptureState extends PlayerState {
    /**
     * Create new CaptureState
     */
    public CaptureState() {}
    @Override
    public void enter(Player player) {
        Texture captureTexture = new Texture("textures/robber.png"); // TODO: Update texture for CaptureState (maybe)
        Sprite captureSprite = new Sprite(captureTexture);
        player.setSprite(captureSprite);
    }

    @Override
    public void exit(Player player) {
    }

    @Override
    public void process(Player player, float delta) {
        player.getLevel().lose();
    }
}
