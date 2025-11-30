package model.elements;

import model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class EnemyTest {

    @Test
    void testConstructor() {
        Position p = new Position(3, 4);
        String name = "enemy_ig";
        Enemy e = new Enemy(p.getX(), p.getY(), name);

        assertEquals(p.getX(), e.getPosition().getX());
        assertEquals(p.getY(), e.getPosition().getY());
        assertEquals(name, e.getName());
    }

    @Test
    void testSetAndGetName() {
        Position p = new Position(3, 4);
        String name = "enemy_ig";
        Enemy e = new Enemy(p.getX(), p.getY(), name);

        assertEquals(name, e.getName());

        String newName = "new_name_ig";
        e.setName(newName);

        assertEquals(newName, e.getName());
    }
}
