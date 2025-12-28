package model.world.elements.item;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ItemFactoryTest {

    @Test
    void testCreateCoin() {

        int x = 10;
        int y = 20;

        Item item = ItemFactory.createItem('C', x, y);


        Assertions.assertNotNull(item, "Deve criar um item para o código 'C'");
        Assertions.assertEquals("coin", item.getName());
        Assertions.assertEquals(x, item.getPosition().getX());
        Assertions.assertEquals(y, item.getPosition().getY());

        Assertions.assertEquals("C", item.getSprite().getSymbol());

        TextColor expectedColor = TextColor.Factory.fromString("#FFD700");
        Assertions.assertEquals(expectedColor, item.getSprite().getColor());
    }

    @Test
    void testCreateKey() {

        int x = 5;
        int y = 5;

        Item item = ItemFactory.createItem('K', x, y);

        Assertions.assertNotNull(item, "Deve criar um item para o código 'K'");

        Assertions.assertEquals("K", item.getSprite().getSymbol());

        TextColor expectedColor = TextColor.Factory.fromString("#15b32d");
        Assertions.assertEquals(expectedColor, item.getSprite().getColor());
    }

    @Test
    void testCreateUnknownItem() {

        Item item = ItemFactory.createItem('Z', 0, 0);


        Assertions.assertNull(item, "Deve retornar null para códigos desconhecidos");
    }
}