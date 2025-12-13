package model.elements;

import model.enums.Direction;

public abstract class Entity extends Element {
    private Direction facing;
    protected int health;

    public Entity(){
        super(0, 0);
        this.facing = Direction.RIGHT;
        this.health = 0;
    }

    public Entity(int x, int y, int h) {
        super(x, y);
        this.facing = Direction.RIGHT;
        this.health = h;
    }

    public Direction getFacing() {
        return facing;
    }

    public void setFacing(Direction facing) {
        this.facing = facing;
    }

    public void decreaseHealth(int amount) {
        this.health -= amount;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    public int getHealth() {
        return health;
    }
}
