package model.world.elements.obstacles;

import model.world.elements.Sprite;

public class Wall extends Obstacle {

    // Constructor
    public Wall(int x, int y) {
        super(x, y, new Sprite("█", "#FF0000", null, true, false));
    }
}