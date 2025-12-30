package model.world.elements.item;

import model.world.elements.Sprite;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class ItemTest {

    @Test
    void testSimpleConstructor() {

        Item item = new Item("Health Potion");

        Assertions.assertEquals("Health Potion", item.getName());
    }

    @Test
    void testComplexConstructor() {

        Sprite mockSprite = Mockito.mock(Sprite.class);
        Item item = new Item(10, 20, "Sword", mockSprite);

        Assertions.assertEquals("Sword", item.getName());
        Assertions.assertEquals(10, item.getPosition().getX());
        Assertions.assertEquals(20, item.getPosition().getY());
        Assertions.assertEquals(mockSprite, item.getSprite());
    }

    @Test
    void testSetName() {
        Item item = new Item("Old Name");
        item.setName("New Name");

        Assertions.assertEquals("New Name", item.getName());
    }

    @Test
    void testEquals_SameName() {

        Item item1 = new Item("Apple");
        Item item2 = new Item("Apple");

        Assertions.assertEquals(item1, item2, "Items with the same name must be equal");
    }

    @Test
    void testEquals_DifferentName() {
        Item item1 = new Item("Apple");
        Item item2 = new Item("Banana");

        Assertions.assertNotEquals(item1, item2, "Items with different names must NOT be equal");
    }

    @Test
    void testEquals_IgnoresPositionAndSprite() {

        Sprite s1 = Mockito.mock(Sprite.class);
        Sprite s2 = Mockito.mock(Sprite.class);


        Item item1 = new Item(0, 0, "Key", s1);
        Item item2 = new Item(100, 100, "Key", s2);

        Assertions.assertEquals(item1, item2, "Equals must verify only the Items name and ignore their position and sprite");
    }

    @Test
    void testEquals_NullAndDifferentClass() {
        Item item = new Item("Rock");

        Assertions.assertNotNull(item, "Item must NOT be null");
        Assertions.assertNotEquals("Rock", item, "Item must NOT be equal to a String object");
    }

    @Test
    void testHashCode() {

        Item item1 = new Item("Gold");
        Item item2 = new Item("Gold");

        Assertions.assertEquals(item1.hashCode(), item2.hashCode(), "Identical items must have the same HashCode");


        Item item3 = new Item("Silver");
        Assertions.assertNotEquals(item1.hashCode(), item3.hashCode());
    }
}