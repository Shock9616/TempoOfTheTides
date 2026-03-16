package org.group13.game.levels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.music.MusicHandler;

/**
 * Level 2 configuration.
 *
 * <p>Defines a larger grid and start/end tiles.</p>
 */
public class Level2 extends Level {

    /**
     * Constructs Level 2.
     */
    private Level2() {
        super(12, 12);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("src/main/resources/music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }

    /**
     * Returns the singleton instance as Level2.
     *
     * @return the current Level2 instance
     */
    public static Level2 getInstance() {
        if (!(instance instanceof Level2)) {
            changeLevel(new Level2());
        }
        return (Level2) instance;
    }

    /**
     * Defines the playable area and start/end tiles for Level 2.
     */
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