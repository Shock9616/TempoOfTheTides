package org.group13.game.music;

/**
 * An exception for the {@link MusicHandler} if there is no music playing
 */
public class NotPlayingException extends Exception {
    /**
     * Create new NotPlayingException
     *
     * @param msg the message to attach to the exception
     */
    public NotPlayingException(String msg) {
        super(msg);
    }
}
