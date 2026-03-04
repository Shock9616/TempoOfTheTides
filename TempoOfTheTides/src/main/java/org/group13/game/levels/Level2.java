package org.group13.game.levels;

import org.group13.game.logic.MusicHandler;

/** Level 2 implementation. */
public class Level2 extends Level {

    public Level2() {
        super(12, 12);
        this.musicHandler = new MusicHandler();
    }

    @Override
    protected void buildLayout() {
        setStartTile(0, 0);
        setEndTile(11, 11);
    }
}