package org.group13.game.logic.entities.player;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.Direction;
import org.group13.game.inputHandler.InputHandler;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.playerState.IdleState;
import org.group13.game.logic.entities.player.playerState.PlayerState;
import org.group13.game.logic.tiles.Tile;
import org.group13.game.music.NotPlayingException;

import java.time.Instant;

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
     * @param position     the {@link Position} to place the player at
     * @param inputHandler a reference to the {@link InputHandler} to use to read player inputs
     * @param level        the {@link Level} the player is in
     */
    public Player(Position position, Level level, InputHandler inputHandler) {
        // Idle is initial state, so use it by default
        Texture idleTexture = new Texture("textures/robber.png");
        Sprite idleSprite = new Sprite(idleTexture);

        super(idleSprite, position, level);
        this.state = new IdleState();
        this.inputHandler = inputHandler;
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
        int x = this.position.getX();
        int y = this.position.getY();

        int boardWidth = this.level.getPlayableAreaEnd().getX() - this.level.getPlayableAreaStart().getX();
        int boardHeight = this.level.getPlayableAreaEnd().getY() - this.level.getPlayableAreaStart().getY();

        switch (direction) {
            case UP -> {
                if (y > 0) {
                    return level.getTileAt(x, y - 1);
                }
            }
            case DOWN -> {
                if (y < boardHeight) {
                    return level.getTileAt(x, y + 1);
                }
            }
            case LEFT -> {
                if (x > 0) {
                    return level.getTileAt(x - 1, y);
                }
            }
            case RIGHT -> {
                if (x < boardWidth) {
                    return level.getTileAt(x + 1, y);
                }
            }
        }

        return this.currentTile();
    }

    /**
     * Return a reference to the player's {@link InputHandler}
     *
     * @return a reference to an {@link InputHandler}
     */
    public InputHandler getInputHandler() {
        return this.inputHandler;
    }

    /**
     * Return the player's current {@link PlayerState}
     *
     * @return the player's current {@link PlayerState}
     */
    public PlayerState getState() {
        return this.state;
    }

    /**
     * Check if the player would trip if they moved at this instant
     *
     * @return true if the player would trip, otherwise false
     */
    public boolean didTrip() {
        try {
            double offBeatBy = this.level.getMusicHandler().offBeatBy(Instant.now());
            return offBeatBy > 0.4;
        } catch (NotPlayingException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
