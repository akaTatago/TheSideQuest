package model.world.elements;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class ElementTest {

    @Test
    void testDefaultConstructor() {

        Element element = new Element();


        Assertions.assertNotNull(element.getPosition(), "A posição não deve ser nula");
        Assertions.assertEquals(0, element.getPosition().getX(), "X default deve ser 0");
        Assertions.assertEquals(0, element.getPosition().getY(), "Y default deve ser 0");
        Assertions.assertNull(element.getSprite(), "O sprite default deve ser nulo");
    }

    @Test
    void testConstructorWithCoordinates() {

        Element element = new Element(10, 20);


        Assertions.assertNotNull(element.getPosition());
        Assertions.assertEquals(10, element.getPosition().getX());
        Assertions.assertEquals(20, element.getPosition().getY());
        Assertions.assertNull(element.getSprite());
    }

    @Test
    void testConstructorWithCoordinatesAndSprite() {

        Sprite mockSprite = Mockito.mock(Sprite.class);


        Element element = new Element(5, 5, mockSprite);


        Assertions.assertEquals(5, element.getPosition().getX());
        Assertions.assertEquals(5, element.getPosition().getY());
        Assertions.assertEquals(mockSprite, element.getSprite(), "O sprite deve ser o mesmo que foi passado");
    }

    @Test
    void testSetAndGetPosition() {

        Element element = new Element();
        Position newPosition = new Position(15, 30);

        element.setPosition(newPosition);

        Assertions.assertEquals(newPosition, element.getPosition());
        Assertions.assertEquals(15, element.getPosition().getX());
        Assertions.assertEquals(30, element.getPosition().getY());
    }

    @Test
    void testSetAndGetSprite() {

        Element element = new Element();
        Sprite mockSprite = Mockito.mock(Sprite.class);


        element.setSprite(mockSprite);


        Assertions.assertNotNull(element.getSprite());
        Assertions.assertEquals(mockSprite, element.getSprite());
    }
}