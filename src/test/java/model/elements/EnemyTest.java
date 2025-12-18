package model.elements;

import com.googlecode.lanterna.TextColor;
import model.Position;
import model.elements.enemy.Enemy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class EnemyTest {
    private Enemy e;
    private Position p;
    private String name;

    @BeforeEach
    void setup() {
        p = new Position(3, 4);
        name = "enemy_ig";
        e = new Enemy(p.getX(), p.getY(), name);
    }

    @Test
    void testConstructor() {
        assertEquals(p.getX(), e.getPosition().getX());
        assertEquals(p.getY(), e.getPosition().getY());
        assertEquals(name, e.getName());
    }

    @Test
    void testSetAndGetName() {
        String newName = "new_name_ig";
        e.setName(newName);

        assertEquals(newName, e.getName());
    }

    @Test
    void testGetSprite() {
        assertEquals("E", e.getSprite().getSymbol());
        TextColor.RGB color = (TextColor.RGB) e.getSprite().getColor();

        assertEquals(255, color.getRed());
        assertEquals(0, color.getGreen());
        assertEquals(0, color.getBlue());
    }
}
