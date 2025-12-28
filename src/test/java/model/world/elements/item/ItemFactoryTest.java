package model.world.elements.item;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ItemFactoryTest {

    @Test
    void testCreateCoin() {
        // Arrange
        int x = 10;
        int y = 20;

        // Act
        Item item = ItemFactory.createItem('C', x, y);

        // Assert
        Assertions.assertNotNull(item, "Deve criar um item para o código 'C'");
        Assertions.assertEquals("coin", item.getName());
        Assertions.assertEquals(x, item.getPosition().getX());
        Assertions.assertEquals(y, item.getPosition().getY());

        // CORREÇÃO: Usar getSymbol() em vez de getCharacter()
        Assertions.assertEquals("C", item.getSprite().getSymbol());

        // Verificar a cor Dourada (#FFD700)
        TextColor expectedColor = TextColor.Factory.fromString("#FFD700");
        Assertions.assertEquals(expectedColor, item.getSprite().getColor());
    }

    @Test
    void testCreateKey() {
        // Arrange
        int x = 5;
        int y = 5;

        // Act
        Item item = ItemFactory.createItem('K', x, y);

        // Assert
        Assertions.assertNotNull(item, "Deve criar um item para o código 'K'");
        Assertions.assertEquals("key", item.getName());

        // CORREÇÃO: Usar getSymbol()
        Assertions.assertEquals("K", item.getSprite().getSymbol());

        // Verificar a cor Verde Específica (#15b32d)
        TextColor expectedColor = TextColor.Factory.fromString("#15b32d");
        Assertions.assertEquals(expectedColor, item.getSprite().getColor());
    }

    @Test
    void testCreateUnknownItem() {
        // Act
        Item item = ItemFactory.createItem('Z', 0, 0);

        // Assert
        Assertions.assertNull(item, "Deve retornar null para códigos desconhecidos");
    }
}