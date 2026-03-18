package org.group13.game.logic.tiles;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.Player;

/**
 * Represents the special {@link Tile} the {@link Player} starts the level on
 */
public class StartTile extends Tile {
    /**
     * Constructs a new StartTile at the provided {@link Position} and with an empty list of {@linkplain Entity Entities}.
     *
     * @param position the {@link Position} of the tile
     */
    public StartTile(Position position) {
        super(position);

        Texture startTileTexture = new Texture("textures/starttile.png");
        this.sprite = new Sprite(startTileTexture);
    }
}
