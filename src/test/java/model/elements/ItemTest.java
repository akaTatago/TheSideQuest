package model.elements;

import model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemTest {

    @Test
    void testConstructor() {
        String name = "super rare item";
        Item e = new Item(name);
        assertEquals(name, e.getName());
    }

    @Test
    void testSetAndGetName() {
        String name = "super rare item";
        Item e = new Item(name);
        assertEquals(name, e.getName());

        assertEquals(name, e.getName());

        String newName = "super mega rare item (trust me bro)";
        e.setName(newName);

        assertEquals(newName, e.getName());
    }
}
