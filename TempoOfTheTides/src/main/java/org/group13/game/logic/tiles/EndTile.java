package org.group13.game.logic.tiles;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;
import org.group13.game.logic.entities.player.Player;

/**
 * Represents the special {@link Tile} the {@link Player} ends the level on
 */
public class EndTile extends Tile {
    /**
     * Constructs a new EndTile at the provided {@link Position} and with an empty list of {@linkplain Entity Entities}.
     *
     * @param position the {@link Position} of the tile
     */
    public EndTile(Position position) {
        super(position);

        Texture startTileTexture = new Texture("textures/endtile.png");
        this.sprite = new Sprite(startTileTexture);
    }
}
