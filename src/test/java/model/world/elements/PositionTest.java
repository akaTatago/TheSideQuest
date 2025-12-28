package model.world.elements;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PositionTest {

    @Test
    void testConstructorAndGetters() {

        Position position = new Position(10, 20);


        Assertions.assertEquals(10, position.getX());
        Assertions.assertEquals(20, position.getY());
    }

    @Test
    void testSetters() {

        Position position = new Position(0, 0);

        position.setX(5);
        position.setY(-5);

        Assertions.assertEquals(5, position.getX());
        Assertions.assertEquals(-5, position.getY());
    }

    @Test
    void testEqualsReflexive() {

        Position p1 = new Position(1, 1);
        Assertions.assertEquals(p1, p1);
    }

    @Test
    void testEqualsSymmetric() {
        Position p1 = new Position(10, 10);
        Position p2 = new Position(10, 10);

        Assertions.assertEquals(p1, p2);
        Assertions.assertEquals(p2, p1);
    }

    @Test
    void testEqualsFailures() {
        Position p1 = new Position(10, 10);


        Assertions.assertNotEquals(p1, new Position(99, 10));


        Assertions.assertNotEquals(p1, new Position(10, 99));


        Assertions.assertNotEquals(null, p1);

        Assertions.assertNotEquals(p1, "Sou uma String");
    }
}