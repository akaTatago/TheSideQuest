package model.elements;

import model.world.Room;
import model.Command;
import model.Position;

public class PlayerCharacter extends Element {

    public PlayerCharacter(int x, int y) {
        super(x, y);
        this.setSprite(new Sprite("#","#000000"));
    }
}

