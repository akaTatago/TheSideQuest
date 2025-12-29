package model.world.elements.obstacles;

import model.world.elements.Sprite;

public class Hole extends Obstacle{
    // Constructor
    public Hole(int x, int y) {
        super(x, y, new Sprite("█", "#B58900", null, true, false));
    }
}
