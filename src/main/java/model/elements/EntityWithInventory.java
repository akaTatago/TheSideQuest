package model.elements;

import model.inventory.Inventory;

public abstract class EntityWithInventory extends Entity {
    protected final Inventory inventory;

    public EntityWithInventory() {
        super();
        this.inventory = new Inventory();
    }

    public EntityWithInventory(int x, int y, int h) {
        super(x, y, h);
        this.inventory = new Inventory();
    }

    public Inventory getInventory() {
        return inventory;
    }
}
