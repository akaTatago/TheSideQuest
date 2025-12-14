package model.elements.obstacles;

import model.Position;
import model.elements.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LockedDoorTest {
    private LockedDoor lockedDoor;
    private Item key;

    @BeforeEach
    void setup() {
        key = new Item("green key");
        lockedDoor = new LockedDoor(5, 10, key);
    }

    @Test
    void setAndGetPosition() {
        Position p = new Position(1, 2);
        lockedDoor.setPosition(p);

        assertEquals(lockedDoor.getPosition(), p);
    }
}
