package model.elements.obstacles;

import model.elements.Item;
import model.elements.Sprite;

public class LockedDoor extends Obstacle {
    private Item key;
    private boolean opened;

    // Default constructor
    public LockedDoor(int x, int y, Item key) {
        super(x, y, new Sprite("█", "#A52A2A", null, true, false));
        this.key = key;
        opened = false; // Default state
    }

    // Other constructor
    public LockedDoor(int x, int y, Item key, boolean opened) {
        super(x, y, new Sprite("█", "#A52A2A", null, true, false));
        this.key = key;
        this.opened = opened;
    }

    public boolean matchingKey(Item key) {
        return this.key == key;
    }

    public void setKey(Item key) {
        this.key = key;
    }

    public Item getKey() {
        return this.key;
    }

    public boolean isOpen() {
        return opened;
    }

    public void setOpened(boolean opened) {
        this.opened = opened;
    }
}
