package model.world.elements;

import model.enums.Direction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class EntityTest {

    // --- CLASSE STUB ---
    // Criamos esta classe interna apenas para poder instanciar e testar a Entity.
    // Ela herda tudo da Entity.
    private static class EntityStub extends Entity {
        public EntityStub() {
            super();
        }

        public EntityStub(int x, int y) {
            super(x, y);
        }
    }

    @Test
    void testDefaultConstructor() {
        // Act
        Entity entity = new EntityStub();

        // Assert
        // Verifica se herda a posição (0,0) da classe Element
        Assertions.assertEquals(0, entity.getPosition().getX());
        Assertions.assertEquals(0, entity.getPosition().getY());

        // Verifica a lógica específica da Entity (facing default = RIGHT)
        Assertions.assertEquals(Direction.RIGHT, entity.getFacing(), "A direção default deve ser RIGHT");
    }

    @Test
    void testConstructorWithCoordinates() {
        // Act
        Entity entity = new EntityStub(10, 5);

        // Assert
        Assertions.assertEquals(10, entity.getPosition().getX());
        Assertions.assertEquals(5, entity.getPosition().getY());
        Assertions.assertEquals(Direction.RIGHT, entity.getFacing(), "Mesmo com coordenadas, a direção default deve ser RIGHT");
    }

    @Test
    void testSetAndGetFacing() {
        // Arrange
        Entity entity = new EntityStub();

        // Act & Assert - Testar mudança para UP
        entity.setFacing(Direction.UP);
        Assertions.assertEquals(Direction.UP, entity.getFacing());

        // Act & Assert - Testar mudança para LEFT
        entity.setFacing(Direction.LEFT);
        Assertions.assertEquals(Direction.LEFT, entity.getFacing());
    }
}