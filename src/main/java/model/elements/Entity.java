package model.elements;

import model.enums.Direction;

public abstract class Entity extends Element {
    private Direction facing;
    private int health;

    public Entity(){
        super(0, 0);
        this.facing = Direction.RIGHT;
        this.health = 0;
    }

    public Entity(int x, int y) {
        super(x, y);
        this.facing = Direction.RIGHT;
    }

    public Direction getFacing() {
        return facing;
    }

    public void setFacing(Direction facing) {
        this.facing = facing;
    }
}
