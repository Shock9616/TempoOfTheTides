package org.group13.game.logic.entities.player;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.Direction;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.levels.Level;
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
    private final InputHandler inputHandler;
    private PlayerState state;

    /**
     * Construct a new player and place them in the {@link IdleState}.
     *
     * @param sprite       the {@link Sprite} to use when drawing the player
     * @param position     the {@link Position} to place the player at
     * @param level        a reference to the {@link Level} the player is in
     * @param inputHandler a reference to the {@link InputHandler} to use to read player inputs
     */
    public Player(Sprite sprite, Position position, Level level, InputHandler inputHandler) {
        super(sprite, position, level);
        this.state = new IdleState();
        this.inputHandler = inputHandler;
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

        int boardWidth = this.level.getPlayableAreaEnd().getTileX() - this.level.getPlayableAreaStart().getTileX();
        int boardHeight = this.level.getPlayableAreaEnd().getTileY() - this.level.getPlayableAreaStart().getTileY();

        switch (direction) {
            case UP -> {
                if (y > 0) {
                    return level.getTileAt(x, y - 1);
                } else {
                    return this.currentTile();
                }
            }
            case DOWN -> {
                if (y < boardHeight) {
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
                if (x < boardWidth) {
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

    /**
     * Return a reference to the player's {@link InputHandler}
     *
     * @return a reference to an {@link InputHandler}
     */
    public InputHandler getInputHandler() {
        return this.inputHandler;
    }
}
