package org.group13.game.testObjects;

import com.badlogic.gdx.audio.Music;
import org.group13.game.music.MusicHandler;
import org.group13.game.music.NotPlayingException;

import java.time.Instant;

public class TestMusicHandler extends MusicHandler {
    private final double offBeatBy;

    /**
     * Construct a new music handler with the provided song and bpm (beats per minute).
     *
     * @param song a {@link Music} object containing the song to be played
     * @param bpm  the bpm of the provided song
     */
    public TestMusicHandler(Music song, int bpm, double offBeatBy) {
        super(song, bpm);
        this.offBeatBy = offBeatBy;
    }

    @Override
    public double offBeatBy(Instant instant) throws NotPlayingException {
        return this.offBeatBy;
    }
}
