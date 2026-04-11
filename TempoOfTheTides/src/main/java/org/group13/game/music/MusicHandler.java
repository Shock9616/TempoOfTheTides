package org.group13.game.music;

import com.badlogic.gdx.audio.Music;

import java.time.Duration;
import java.time.Instant;

/**
 * Handles playing and stopping the game's soundtrack, and provides a method to tell how offbeat an event is
 */
public class MusicHandler {
    private final Music song;
    private final int bpm;
    private Instant startedAt;


    /**
     * Construct a new music handler with the provided song and bpm (beats per minute).
     *
     * @param song a {@link Music} object containing the song to be played
     * @param bpm  the bpm of the provided song
     */
    public MusicHandler(Music song, int bpm) {
        this.song = song;
        this.bpm = bpm;
        this.startedAt = null;
        this.song.setLooping(true);
    }

    /**
     * Start playing the music handler's song on loop until told to stop
     */
    public void startLoop() {
        this.song.play();
        this.startedAt = Instant.now();
    }

    /**
     * Stop playing the music handler's song
     */
    public void stopLoop() {
        this.song.stop();
        this.startedAt = null;
    }

    /**
     * Returns a double representing how off beat an event was.
     *
     * <p>Calculates how close to the beat by subtracting the instant that an event happened at from the instant the
     * song started playing at, and then performing a mod calculation with the period of the song. Returns a double
     * between 0 and 1 where the more on beat the event was the closer it is to 0.</p>
     *
     * <p>If the song is not currently playing, it throws a {@link NotPlayingException}.</p>
     *
     * @param instant the exact moment in time that an event happened
     * @return an integer representing how close that even was to the beat of the currently playing song, or null if the
     * song isn't currently playing
     * @throws NotPlayingException if there is no song currently playing
     */
    public double offBeatBy(Instant instant) throws NotPlayingException {
        if (this.startedAt == null) {
            throw new NotPlayingException("There is no song currently playing.");
        }

        double timeSinceStarted = Duration.between(this.startedAt, instant).toNanos() / 1_000_000_000.0;
        double beatPeriod = 60.0 / this.bpm;
        double positionInBeat = timeSinceStarted % beatPeriod;

        return Math.min(positionInBeat, beatPeriod - positionInBeat) / (beatPeriod / 2.0);
    }

    /**
     * Get the period of the beat (number of seconds per beat).
     *
     * @return a float representing how many seconds pass per beat
     */
    public float getBeatPeriod() {
        return (float) (60.0 / this.bpm);
    }
}

