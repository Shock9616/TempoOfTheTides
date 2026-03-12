package org.group13.game.levels;

import org.group13.game.logic.MusicHandler;

/**
 * Level 1.
 *
 * <p>Sets up the grid size and places the start/end tiles.</p>
 */
public class Level1 extends Level {

    /** Constructs Level 1. */
    public Level1() {
        super(10, 10);
        this.musicHandler = new MusicHandler();
    }

    /** Defines start/end tile locations and playable area for Level 1. */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1); // playable grid bounds
        setStartTile(0, 0);
        setEndTile(9, 9);
    }

    @Override
    protected void spawnEnemies() {
        // TODO: Add enemy placements once Enemy extends Entity
    }

    @Override
    protected void spawnRewards() {
        // TODO: Add reward placements once Reward extends Entity
    }

    @Override
    protected void spawnTraps() {
        // TODO: Add trap placements once Trap extends Entity
    }

    @Override
    protected void spawnBarriers() {
        // TODO: Add barrier placements once Barrier extends Entity
    }
}