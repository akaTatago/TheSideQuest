package model.world.elements;

import model.enums.Direction;

public abstract class Entity extends Element {
    private Direction facing;

    public Entity(int x, int y) {
        super(x, y);
        this.facing = Direction.RIGHT;
    }

    public Entity(){
        this(0, 0);
    }

    public Direction getFacing() {
        return facing;
    }

    public void setFacing(Direction facing) {
        this.facing = facing;
    }
}
