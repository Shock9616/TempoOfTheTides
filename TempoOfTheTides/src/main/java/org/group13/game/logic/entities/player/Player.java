package org.group13.game.logic.entities.player;

import org.group13.game.Direction;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.playerState.IdleState;
import org.group13.game.logic.entities.player.playerState.PlayerState;
import org.group13.game.logic.tiles.Tile;

/**
 * Represents the player entity, and through {@link PlayerState}s, encapsulates all logic related to movement,
 * collision, taking damage, etc.
 */
public class Player extends Entity {
    private PlayerState state;

    /**
     * Construct a new player and place them in the {@link IdleState}.
     */
    public Player() {
        super();
        this.state = new IdleState();
    }

    @Override
    public void ready() {
    }

    @Override
    public void process(float delta) {
        this.state.process(this, delta);
    }

    /**
     * Change the player's {@link PlayerState} to the provided new {@link PlayerState}.
     *
     * @param newState the new {@link PlayerState} to replace the player's current {@link PlayerState} with
     */
    protected void changeState(PlayerState newState) {
        if (this.state != null) {
            this.state.exit(this);
        }
        this.state = newState;
        this.state.enter(this);
    }

    /**
     * Return a reference to the {@link Tile} in the given {@link Direction} from the player
     *
     * @param direction the {@link Direction} to get the tile for
     * @return a reference to the {@link Tile} in the provided {@link Direction}
     */
    protected Tile tileInDirection(Direction direction) {
        return new Tile(new Position()); // TODO: Actually get the tile in the given direction
    }
}
