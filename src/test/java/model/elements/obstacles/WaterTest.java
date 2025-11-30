package model.elements.obstacles;

import model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WaterTest {
    private Water water;

    @BeforeEach
    void setup() {
        water = new Water(5, 10);
    }

    @Test
    void setAndGetPosition() {
        Position p = new Position(1, 2);
        water.setPosition(p);

        assertEquals(water.getPosition(), p);
    }
}
