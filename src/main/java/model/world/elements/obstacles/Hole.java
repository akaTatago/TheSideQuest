package model.world.elements.obstacles;

import model.world.elements.Sprite;

public class Hole extends Obstacle{
    // Constructor
    public Hole(int x, int y) {
        super(x, y, new Sprite("█", "#000000", null, true, false));
    }
}
