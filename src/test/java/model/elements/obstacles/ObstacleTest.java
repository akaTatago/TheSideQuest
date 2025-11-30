package model.elements.obstacles;

import model.Position;
import model.elements.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class ObstacleTest {
    private Obstacle obstacle;

    static class TestObstacle extends Obstacle {
        public TestObstacle(int x, int y) { super(x, y); }
        public TestObstacle(int x, int y, Sprite sprite) { super(x, y, sprite); }
    }

    @BeforeEach
    void setup() {
        obstacle = new TestObstacle(5, 10);
    }

    @Test
    void testConstructor() {
        assertEquals(new Position(5, 10), obstacle.getPosition());
    }

    @Test
    void testOtherConstructor() {
        Sprite sprite = mock(Sprite.class);
        obstacle = new TestObstacle(4, 11, sprite);
        assertEquals(new Position(4, 11), obstacle.getPosition());
        assertEquals(sprite, obstacle.getSprite());
    }

    @Test
    void setAndGetPosition() {
        Position p = new Position(1, 2);
        obstacle.setPosition(p);

        assertEquals(obstacle.getPosition(), p);
    }
}
