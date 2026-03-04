package org.group13.game.levels;

import org.group13.game.logic.MusicHandler;

/** Level 3 implementation. */
public class Level3 extends Level {

    public Level3() {
        super(15, 10);
        this.musicHandler = new MusicHandler();
    }

    @Override
    protected void buildLayout() {
        setStartTile(0, 0);
        setEndTile(14, 9);
    }
}