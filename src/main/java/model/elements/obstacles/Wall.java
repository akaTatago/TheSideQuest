package model.elements.obstacles;

import model.elements.Sprite;

public class Wall extends Obstacle {

    // Constructor
    public Wall(int x, int y) {
        super(x, y, new Sprite("█", "#FF0000", null, true, false));
    }
}