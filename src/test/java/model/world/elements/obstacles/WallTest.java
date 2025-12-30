package model.world.elements.obstacles;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class WallTest {

    @Test
    void testWallConstructorAndSprite() {

        int x = 15;
        int y = 30;


        Wall wall = new Wall(x, y);

        Assertions.assertEquals(x, wall.getPosition().getX());
        Assertions.assertEquals(y, wall.getPosition().getY());

        Assertions.assertNotNull(wall.getSprite(), "Wall must have a sprite");
        Assertions.assertEquals("█", wall.getSprite().getSymbol());


        TextColor expectedColor = TextColor.Factory.fromString("#586E75");
        Assertions.assertEquals(expectedColor, wall.getSprite().getColor());
    }

    @Test
    void testWallIsObstacle() {
        Wall wall = new Wall(0, 0);

        Assertions.assertInstanceOf(Obstacle.class, wall);
    }
}