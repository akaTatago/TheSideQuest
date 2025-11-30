package model.elements.obstacles;

import model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LockedDoorTest {
    private LockedDoor lockedDoor;

    @BeforeEach
    void setup() {
        lockedDoor = new LockedDoor(5, 10);
    }

    @Test
    void setAndGetPosition() {
        Position p = new Position(1, 2);
        lockedDoor.setPosition(p);

        assertEquals(lockedDoor.getPosition(), p);
    }
}
