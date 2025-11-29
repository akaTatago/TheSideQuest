package model.elements.obstacles;

import model.elements.Element;
import model.elements.Sprite;

public abstract class Obstacle extends Element {

    public Obstacle (int x, int y) {
        super(x, y);
    }

    public Obstacle (int x, int y, Sprite sprite) {
        super(x, y, sprite);
    }
}
