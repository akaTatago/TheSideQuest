package model.world.elements.item;

import model.world.elements.Sprite;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class ItemTest {

    @Test
    void testSimpleConstructor() {
        // Testa o construtor simples Item(String name)
        Item item = new Item("Health Potion");

        Assertions.assertEquals("Health Potion", item.getName());
    }

    @Test
    void testComplexConstructor() {
        // Testa o construtor com posição e sprite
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
        // DOIS itens com o mesmo nome devem ser considerados IGUAIS
        // Isto é crucial para o Inventory agrupar items
        Item item1 = new Item("Apple");
        Item item2 = new Item("Apple");

        Assertions.assertEquals(item1, item2, "Itens com o mesmo nome devem ser iguais");
    }

    @Test
    void testEquals_DifferentName() {
        Item item1 = new Item("Apple");
        Item item2 = new Item("Banana");

        Assertions.assertNotEquals(item1, item2, "Itens com nomes diferentes não devem ser iguais");
    }

    @Test
    void testEquals_IgnoresPositionAndSprite() {
        // Verifica se o equals ignora tudo exceto o nome
        Sprite s1 = Mockito.mock(Sprite.class);
        Sprite s2 = Mockito.mock(Sprite.class);

        // Mesmo nome, mas posições e sprites diferentes
        Item item1 = new Item(0, 0, "Key", s1);
        Item item2 = new Item(100, 100, "Key", s2);

        Assertions.assertEquals(item1, item2, "O equals deve basear-se APENAS no nome, ignorando posição ou sprite");
    }

    @Test
    void testEquals_NullAndDifferentClass() {
        Item item = new Item("Rock");

        Assertions.assertNotEquals(item, null, "Não deve ser igual a null");
        Assertions.assertNotEquals(item, "Rock", "Não deve ser igual a uma String");
    }

    @Test
    void testHashCode() {
        // Se equals é true, hashCode TEM de ser igual
        Item item1 = new Item("Gold");
        Item item2 = new Item("Gold");

        Assertions.assertEquals(item1.hashCode(), item2.hashCode(), "Itens iguais devem ter o mesmo HashCode");

        // Items diferentes devem (idealmente) ter hashCodes diferentes
        Item item3 = new Item("Silver");
        Assertions.assertNotEquals(item1.hashCode(), item3.hashCode());
    }
}