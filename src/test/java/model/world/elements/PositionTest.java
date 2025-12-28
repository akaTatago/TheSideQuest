package model.world.elements;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PositionTest {

    @Test
    void testConstructorAndGetters() {
        // Act
        Position position = new Position(10, 20);

        // Assert
        Assertions.assertEquals(10, position.getX());
        Assertions.assertEquals(20, position.getY());
    }

    @Test
    void testSetters() {
        // Arrange
        Position position = new Position(0, 0);

        // Act
        position.setX(5);
        position.setY(-5);

        // Assert
        Assertions.assertEquals(5, position.getX());
        Assertions.assertEquals(-5, position.getY());
    }

    @Test
    void testEqualsReflexive() {
        // Verifica se o objeto é igual a ele próprio (this == o)
        Position p1 = new Position(1, 1);
        Assertions.assertEquals(p1, p1);
    }

    @Test
    void testEqualsSymmetric() {
        // Verifica se dois objetos diferentes com os mesmos valores são considerados iguais
        Position p1 = new Position(10, 10);
        Position p2 = new Position(10, 10);

        Assertions.assertEquals(p1, p2);
        Assertions.assertEquals(p2, p1);
    }

    @Test
    void testEqualsFailures() {
        Position p1 = new Position(10, 10);

        // 1. Verificar diferença no X
        Assertions.assertNotEquals(p1, new Position(99, 10));

        // 2. Verificar diferença no Y
        Assertions.assertNotEquals(p1, new Position(10, 99));

        // 3. Verificar null
        Assertions.assertNotEquals(null, p1);

        // 4. Verificar outro tipo de objeto (String)
        Assertions.assertNotEquals(p1, "Sou uma String");
    }
}