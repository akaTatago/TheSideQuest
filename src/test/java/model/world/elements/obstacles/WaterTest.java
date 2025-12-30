package model.world.elements.obstacles;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class WaterTest {

    @Test
    void testWaterConstructorAndSprite() {

        int x = 2;
        int y = 3;


        Water water = new Water(x, y);

        Assertions.assertEquals(x, water.getPosition().getX());
        Assertions.assertEquals(y, water.getPosition().getY());


        Assertions.assertNotNull(water.getSprite(), "Water must have a sprite");
        Assertions.assertEquals("█", water.getSprite().getSymbol());

        TextColor expectedColor = TextColor.Factory.fromString("#2AA198");
        Assertions.assertEquals(expectedColor, water.getSprite().getColor());
    }

    @Test
    void testWaterIsObstacle() {
        Water water = new Water(0, 0);
        Assertions.assertInstanceOf(Obstacle.class, water, "Water must be an instance of Obstacle");
    }
}