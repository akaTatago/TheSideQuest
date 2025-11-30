package model.elements.obstacles;

import model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HoleTest {
    private Hole hole;

    @BeforeEach
    void setup() {
        hole = new Hole(5, 10);
    }

    @Test
    void setAndGetPosition() {
        Position p = new Position(1, 2);
        hole.setPosition(p);

        assertEquals(hole.getPosition(), p);
    }
}
