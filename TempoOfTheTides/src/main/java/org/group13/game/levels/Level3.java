package org.group13.game.levels;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import org.group13.game.music.MusicHandler;

/**
 * Level 3 configuration.
 *
 * <p>Final level layout with a rectangular grid.</p>
 */
public class Level3 extends Level {

    /**
     * Constructs Level 3.
     */
    private Level3() {
        super(15, 10);
        Music music = Gdx.audio.newMusic(Gdx.files.internal("src/main/resources/music/TempoOfTheTides.wav"));
        this.musicHandler = new MusicHandler(music, 100);
        this.musicHandler.startLoop();
    }

    /**
     * Returns the singleton instance as Level3.
     *
     * @return the current Level3 instance
     */
    public static Level3 getInstance() {
        if (!(instance instanceof Level3)) {
            changeLevel(new Level3());
        }
        return (Level3) instance;
    }

    /**
     * Defines the playable area and start/end tiles for Level 3.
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