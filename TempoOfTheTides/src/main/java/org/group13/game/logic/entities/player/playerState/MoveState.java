package org.group13.game.logic.entities.player.playerState;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.logic.entities.Barrier;
import org.group13.game.logic.entities.Enemy;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.Trap;
import org.group13.game.logic.entities.player.Player;
import org.group13.game.logic.tiles.Tile;

/**
 * Encapsulates logic that has to do with the {@link Player} moving between tiles
 *
 * <p>Assuming that there is no {@link Barrier} on the tile the {@link Player} tries to move to from the
 * {@link IdleState}, they will enter this state. From here they can:
 * <ul>
 *     <li>successfully complete a move (transitioning back to the {@link IdleState}</li>
 *     <li>take damage if moving onto the same tile as a {@link Trap} (transitioning to the {@link DamageState})</li>
 *     <li>be captured if moving onto the same tile as an {@link Enemy} (transitioning to the {@link CaptureState})</li>
 * </ul>
 * </p>
 */
public class MoveState extends PlayerState {
    private final Tile target;
    private final Tile previous;

    private boolean alreadyMoved = false;
    private float moveTimer = 0.2f;

    /**
     * Construct a new move state to handle moving the {@link Player} from the previous {@link Tile} to the target
     * {@link Tile}
     *
     * @param target   the tile to move the {@link Player} to
     * @param previous the tile to move the {@link Player} from
     */
    public MoveState(Tile target, Tile previous) {
        this.target = target;
        this.previous = previous;
    }

    @Override
    public void enter(Player player) {
        Texture moveTexture = new Texture("textures/robber.png"); // TODO: Update texture for MoveState (maybe)
        Sprite moveSprite = new Sprite(moveTexture);
        player.setSprite(moveSprite);
    }

    @Override
    public void exit(Player player) {

    }

    @Override
    public void process(Player player, float delta) {
        // TODO: Animate moving between tiles (polish)

        // Prevent button spamming to move more than one tile per beat
        if (!alreadyMoved) {
            player.getPosition().setX(target.getPosition().getX());
            player.getPosition().setY(target.getPosition().getY());
            previous.removeEntity(player);
            target.addEntity(player);

            this.alreadyMoved = true;
        }

        this.moveTimer -= delta;

        if (moveTimer > 0) {
            return;
        }

        // Switch state based on entities on new tile
        for (Entity e : target.getEntities()) {
            if (e instanceof Trap) {
                player.changeState(new DamageState());
                break;
            } else if (e instanceof Enemy) {
                player.changeState(new CaptureState());
                break;
            } else {
                player.changeState(new IdleState());
            }
        }
    }
}
