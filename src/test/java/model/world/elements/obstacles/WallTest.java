package model.world.elements.obstacles;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class WallTest {

    @Test
    void testWallConstructorAndSprite() {
        // Arrange
        int x = 15;
        int y = 30;

        // Act
        Wall wall = new Wall(x, y);

        // Assert
        // 1. Verificar posição herdada de Element
        Assertions.assertEquals(x, wall.getPosition().getX());
        Assertions.assertEquals(y, wall.getPosition().getY());

        // 2. Verificar o Símbolo
        Assertions.assertNotNull(wall.getSprite(), "A Wall deve ter um sprite");
        Assertions.assertEquals("█", wall.getSprite().getSymbol());

        // 3. Verificar a cor Vermelha (#FF0000)
        // Criamos o objeto esperado para comparar com o que está no Sprite
        TextColor expectedColor = TextColor.Factory.fromString("#FF0000");
        Assertions.assertEquals(expectedColor, wall.getSprite().getColor(),
                "A cor da parede deve ser vermelha (#FF0000)");
    }

    @Test
    void testWallIsObstacle() {
        Wall wall = new Wall(0, 0);
        // Garante que a hierarquia de classes está correta
        Assertions.assertTrue(wall instanceof Obstacle);
    }
}