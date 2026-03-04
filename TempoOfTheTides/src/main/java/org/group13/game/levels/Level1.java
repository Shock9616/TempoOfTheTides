package org.group13.game.levels;

import org.group13.game.logic.MusicHandler;

/** Level 1 implementation. */
public class Level1 extends Level {

    public Level1() {
        super(10, 10);
        this.musicHandler = new MusicHandler();
    }

    @Override
    protected void buildLayout() {
        setStartTile(0, 0);
        setEndTile(9, 9);
    }
}