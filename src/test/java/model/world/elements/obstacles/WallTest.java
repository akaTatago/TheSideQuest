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

        Assertions.assertNotNull(wall.getSprite(), "A Wall deve ter um sprite");
        Assertions.assertEquals("█", wall.getSprite().getSymbol());


        TextColor expectedColor = TextColor.Factory.fromString("#FF0000");
        Assertions.assertEquals(expectedColor, wall.getSprite().getColor(),
                "A cor da parede deve ser vermelha (#FF0000)");
    }

    @Test
    void testWallIsObstacle() {
        Wall wall = new Wall(0, 0);

        Assertions.assertTrue(wall instanceof Obstacle);
    }
}