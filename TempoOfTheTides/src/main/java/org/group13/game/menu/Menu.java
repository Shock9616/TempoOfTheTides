package org.group13.game.menu;

public class Menu {
    private float width;
    private float height;

    private float x;
    private float y;
    private float spaceBetweenButtons;


    public Menu(){
        width = 10f;
        height = 10f;

        x = 0;
        y = 0;
        spaceBetweenButtons = 1;
    }

    public float getWidth(){
        return width;
    }

    public float getHeight(){
        return height;
    }

}
