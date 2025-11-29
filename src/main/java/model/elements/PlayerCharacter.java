package model.elements;

import model.World.Room;
import model.Command;
import model.Position;


public class PlayerCharacter extends Element {
    public PlayerCharacter(int x, int y){
        Position pos = new Position(x,y);
        this.setPosition(pos);
        this.setSprite(new Sprite("⦻","#FFFFFF"));
    }

    public Position moveUp() {
        return new Position(this.getPosition().getX(), this.getPosition().getY() - 1);
    }

    public Position moveDown() {
        return new Position(this.getPosition().getX(), this.getPosition().getY() + 1);
    }

    public Position moveLeft() {
        return new Position(this.getPosition().getX() - 1, this.getPosition().getY());
    }

    public Position moveRight() {
        return new Position(this.getPosition().getX() + 1, this.getPosition().getY());
    }


    public void update(Command action, Room room) {
        Position newPos = switch(action) {
            case UP -> moveUp();
            case DOWN -> moveDown();
            case LEFT -> moveLeft();
            case RIGHT -> moveRight();
            default -> getPosition();
        };

        // só atualiza se não houver parede
        if (room.isPositionFree(newPos.getX(), newPos.getY())) {
            setPosition(newPos);
        }
    }
}

