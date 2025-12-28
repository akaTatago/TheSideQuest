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


        Assertions.assertNotNull(water.getSprite(), "A água deve ter um sprite");
        Assertions.assertEquals("█", water.getSprite().getSymbol());

        TextColor expectedColor = TextColor.Factory.fromString("#0000FF");
        Assertions.assertEquals(expectedColor, water.getSprite().getColor(),
                "A cor da água deve ser azul (#0000FF)");
    }

    @Test
    void testWaterIsObstacle() {
        Water water = new Water(0, 0);
        Assertions.assertTrue(water instanceof Obstacle, "Water deve herdar de Obstacle");
    }
}