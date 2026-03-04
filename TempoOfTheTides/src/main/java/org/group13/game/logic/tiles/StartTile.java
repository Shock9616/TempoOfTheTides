package org.group13.game.logic.tiles;

import org.group13.game.logic.Position;
import org.group13.game.logic.entities.Entity;

public class StartTile extends Tile {
    /**
     * Constructs a new StartTile at the provided {@link Position} and with an empty list of {@linkplain Entity Entities}.
     *
     * @param position the {@link Position} of the tile
     */
    public StartTile(Position position) {
        super(position);
    }
}
