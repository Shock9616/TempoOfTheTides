package org.group13.game.logic.entities;

import com.badlogic.gdx.graphics.g2d.Sprite;
import org.group13.game.levels.Level;
import org.group13.game.logic.Position;

public class Trap extends Entity {
    int damage;
    public Trap(Position position, Level level, Sprite sprite, int damage) {
        super(sprite, position, level);
        this.damage = damage;
    }

    @Override
    public void ready() {}

    @Override
    public void process(float delta) {}
    public int dealDamage() {

        return 0;
    }
}
