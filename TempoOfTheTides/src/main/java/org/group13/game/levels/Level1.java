package org.group13.game.levels;

import org.group13.game.logic.MusicHandler;

/**
 * Level 1.
 *
 * <p>Sets up the grid size and places the start/end tiles.</p>
 */
public class Level1 extends Level {

    /**
     * Constructs Level 1.
     */
    private Level1() {
        super(10, 10);
        this.musicHandler = new MusicHandler();
    }

    /**
     * Returns the singleton instance as Level1.
     *
     * @return the current Level1 instance
     */
    public static Level1 getInstance() {
        if (!(instance instanceof Level1)) {
            changeLevel(new Level1());
        }
        return (Level1) instance;
    }

    /** Defines start/end tile locations for Level 1. */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1);
        setStartTile(0, 0);
        setEndTile(width - 1, height - 1);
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