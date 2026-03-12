package org.group13.game.levels;

import org.group13.game.logic.MusicHandler;

/**
 * Level 2 configuration.
 *
 * <p>Defines a larger grid and start/end tiles.</p>
 */
public class Level2 extends Level {

    /**
     * Constructs Level 2.
     */
    public Level2() {
        super(12, 12);
        this.musicHandler = new MusicHandler();
    }

    /**
     * Defines the playable area and start/end tiles for Level 2.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1); // playable bounds
        setStartTile(0, 0);
        setEndTile(width - 1, height - 1);
    }

    /**
     * Spawns enemies for Level 2.
     */
    @Override
    protected void spawnEnemies() {
        // TODO: Add enemy placements once Enemy extends Entity
    }

    /**
     * Spawns rewards for Level 2.
     */
    @Override
    protected void spawnRewards() {
        // TODO: Add reward placements once Reward extends Entity
    }

    /**
     * Spawns traps for Level 2.
     */
    @Override
    protected void spawnTraps() {
        // TODO: Add trap placements once Trap extends Entity
    }

    /**
     * Spawns barriers for Level 2.
     */
    @Override
    protected void spawnBarriers() {
        // TODO: Add barrier placements once Barrier extends Entity
    }
}