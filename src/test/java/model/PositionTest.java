package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void testGettersAndSetters() {
        Position pos = new Position(5, 10);

        // Verifica getters
        assertEquals(5, pos.getX());
        assertEquals(10, pos.getY());

        // Altera valores com setters
        pos.setX(7);
        pos.setY(15);

        // Verifica se foram alterados
        assertEquals(7, pos.getX());
        assertEquals(15, pos.getY());
    }

    @Test
    void testEqualsSameObject() {
        Position pos = new Position(3, 4);
        assertTrue(pos.equals(pos)); // Mesmo objeto
    }

    @Test
    void testEqualsNull() {
        Position pos = new Position(3, 4);
        assertFalse(pos.equals(null));
    }

    @Test
    void testEqualsDifferentClass() {
        Position pos = new Position(3, 4);
        assertFalse(pos.equals("NotAPosition"));
    }

    @Test
    void testEqualsDifferentPosition() {
        Position pos1 = new Position(3, 4);
        Position pos2 = new Position(5, 4);
        Position pos3 = new Position(3, 6);

        assertFalse(pos1.equals(pos2));
        assertFalse(pos1.equals(pos3));
    }

    @Test
    void testEqualsSameValues() {
        Position pos1 = new Position(7, 8);
        Position pos2 = new Position(7, 8);

        assertTrue(pos1.equals(pos2));
    }
}
