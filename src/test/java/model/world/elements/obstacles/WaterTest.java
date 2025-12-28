package model.world.elements.obstacles;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class WaterTest {

    @Test
    void testWaterConstructorAndSprite() {
        // Arrange
        int x = 2;
        int y = 3;

        // Act
        Water water = new Water(x, y);

        // Assert
        // 1. Verificar posição
        Assertions.assertEquals(x, water.getPosition().getX());
        Assertions.assertEquals(y, water.getPosition().getY());

        // 2. Verificar o Símbolo do Sprite
        Assertions.assertNotNull(water.getSprite(), "A água deve ter um sprite");
        Assertions.assertEquals("█", water.getSprite().getSymbol());

        // 3. Verificar a cor Azul (#0000FF)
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