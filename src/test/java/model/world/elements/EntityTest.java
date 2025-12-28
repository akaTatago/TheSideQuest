package model.world.elements;

import model.enums.Direction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class EntityTest {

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

        Entity entity = new EntityStub();

        Assertions.assertEquals(0, entity.getPosition().getX());
        Assertions.assertEquals(0, entity.getPosition().getY());

        Assertions.assertEquals(Direction.RIGHT, entity.getFacing(), "A direção default deve ser RIGHT");
    }

    @Test
    void testConstructorWithCoordinates() {

        Entity entity = new EntityStub(10, 5);

        Assertions.assertEquals(10, entity.getPosition().getX());
        Assertions.assertEquals(5, entity.getPosition().getY());
        Assertions.assertEquals(Direction.RIGHT, entity.getFacing(), "Mesmo com coordenadas, a direção default deve ser RIGHT");
    }

    @Test
    void testSetAndGetFacing() {

        Entity entity = new EntityStub();

        entity.setFacing(Direction.UP);
        Assertions.assertEquals(Direction.UP, entity.getFacing());
        entity.setFacing(Direction.LEFT);
        Assertions.assertEquals(Direction.LEFT, entity.getFacing());
    }
}