package org.group13.game.logic.entities.player.playerState;

import org.group13.game.logic.entities.player.Player;

/**
 * Encapsulates logic that has to do with the {@link Player} being captured (losing the game).
 */
public class CaptureState extends PlayerState {
    @Override
    public void enter(Player player) {

    }

    @Override
    public void exit(Player player) {

    }

    @Override
    public void process(Player player, float delta) {
        player.getLevel().lose();
    }
}
