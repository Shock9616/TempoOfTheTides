package org.group13.game.levels;

import org.group13.game.logic.MusicHandler;

/**
 * Level 3 configuration.
 *
 * <p>Final level layout with a rectangular grid.</p>
 */
public class Level3 extends Level {

    /**
     * Constructs Level 3.
     */
    public Level3() {
        super(15, 10);
        this.musicHandler = new MusicHandler();
    }

    /**
     * Defines playable area and start/end tiles for Level 3.
     */
    @Override
    protected void buildLayout() {
        setPlayableArea(0, 0, width - 1, height - 1); // playable bounds
        setStartTile(0, 0);
        setEndTile(width - 1, height - 1);
    }

    /**
     * Spawns enemies for Level 3.
     */
    @Override
    protected void spawnEnemies() {
        // TODO: Add enemy placements once Enemy extends Entity
    }

    /**
     * Spawns rewards for Level 3.
     */
    @Override
    protected void spawnRewards() {
        // TODO: Add reward placements once Reward extends Entity
    }

    /**
     * Spawns traps for Level 3.
     */
    @Override
    protected void spawnTraps() {
        // TODO: Add trap placements once Trap extends Entity
    }

    /**
     * Spawns barriers for Level 3.
     */
    @Override
    protected void spawnBarriers() {
        // TODO: Add barrier placements once Barrier extends Entity
    }
}