package model.world.elements.obstacles;

import model.world.elements.Sprite;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class ObstacleTest {

    private static class TestObstacle extends Obstacle {
        public TestObstacle(int x, int y) {
            super(x, y);
        }

        public TestObstacle(int x, int y, Sprite sprite) {
            super(x, y, sprite);
        }
    }

    @Test
    void testConstructorWithPosition() {

        Obstacle obstacle = new TestObstacle(10, 20);


        Assertions.assertEquals(10, obstacle.getPosition().getX());
        Assertions.assertEquals(20, obstacle.getPosition().getY());
    }

    @Test
    void testConstructorWithPositionAndSprite() {

        Sprite mockSprite = Mockito.mock(Sprite.class);

        Obstacle obstacle = new TestObstacle(5, 5, mockSprite);

        Assertions.assertEquals(5, obstacle.getPosition().getX());
        Assertions.assertEquals(5, obstacle.getPosition().getY());
        Assertions.assertEquals(mockSprite, obstacle.getSprite());
    }
}