package org.group13.game.logic.entities.player;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.Direction;
import org.group13.game.Drawable;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.levels.Level;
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
    private final InputHandler inputHandler;

    /**
     * Construct a new player and place them in the {@link IdleState}.
     */
    public Player(Level level, Sprite sprite, InputHandler inputHandler) {
        super(level, sprite);
        this.state = new IdleState();
        this.inputHandler = inputHandler;
        // TODO: Set position to StartTile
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
    public void changeState(PlayerState newState) {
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
    public Tile tileInDirection(Direction direction) {
        int x = this.position.getTileX();
        int y = this.position.getTileY();

        switch (direction) {
            case UP -> {
                if (y > 0) {
                    return level.getTileAt(x, y - 1);
                } else {
                    return this.currentTile();
                }
            }
            case DOWN -> {
                if (y < 16) { // TODO: Don't know size of the board
                    return level.getTileAt(x, y + 1);
                } else {
                    return this.currentTile();
                }
            }
            case LEFT -> {
                if (x > 0) {
                    return level.getTileAt(x - 1, y);
                } else {
                    return this.currentTile();
                }
            }
            case RIGHT -> {
                if (x < 16) { // TODO: Don't know size of the board
                    return level.getTileAt(x + 1, y);
                } else {
                    return this.currentTile();
                }
            }
            default -> {
                return this.currentTile();
            }
        }
    }

    public InputHandler getInputHandler() {
        return this.inputHandler;
    }
}
