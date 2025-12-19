package model.world.elements.obstacles;

import model.world.elements.Sprite;

public class Water extends Obstacle {

    // Constructor
    public Water(int x, int y) {
        super(x, y, new Sprite("█", "#0000FF", null, true, false));
    }
}
