package model.world.elements.obstacles;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class EmptySpaceTest {

    @Test
    void testConstructor() {
        // Arrange
        int x = 7;
        int y = 14;

        // Act
        EmptySpace emptySpace = new EmptySpace(x, y);

        // Assert
        // Verifica se a posição foi corretamente passada para a classe pai
        Assertions.assertEquals(x, emptySpace.getPosition().getX(), "O X deve ser 7");
        Assertions.assertEquals(y, emptySpace.getPosition().getY(), "O Y deve ser 14");
    }

    @Test
    void testInheritance() {
        EmptySpace emptySpace = new EmptySpace(0, 0);

        // Verifica se a classe realmente herda de Obstacle
        Assertions.assertTrue(emptySpace instanceof Obstacle, "EmptySpace deve ser uma instância de Obstacle");
    }
}