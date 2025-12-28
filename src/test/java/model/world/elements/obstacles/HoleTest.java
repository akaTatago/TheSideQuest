package model.world.elements.obstacles;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class HoleTest {

    @Test
    void testHoleConstructorAndSprite() {
        // Arrange
        int x = 5;
        int y = 8;

        // Act
        Hole hole = new Hole(x, y);

        // Assert
        // 1. Verificar posição
        Assertions.assertEquals(x, hole.getPosition().getX());
        Assertions.assertEquals(y, hole.getPosition().getY());

        // 2. Verificar o Símbolo
        Assertions.assertNotNull(hole.getSprite(), "O Hole deve ter um sprite");
        Assertions.assertEquals("█", hole.getSprite().getSymbol());

        // 3. CORREÇÃO DA COR: Comparar objetos TextColor em vez de Strings
        TextColor expectedColor = TextColor.Factory.fromString("#000000");

        // O Lanterna implementa o equals() para TextColor, logo isto é o mais seguro:
        Assertions.assertEquals(expectedColor, hole.getSprite().getColor(),
                "A cor deve ser preto (#000000)");
    }
}