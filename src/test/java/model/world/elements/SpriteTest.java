package model.world.elements;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SpriteTest {

    @Test
    void testDefaultConstructor() {
        // Act
        Sprite sprite = new Sprite();

        // Assert
        Assertions.assertEquals("#", sprite.getSymbol());

        // Verifica se a cor default é Branco (#FFFFFF)
        TextColor white = TextColor.Factory.fromString("#FFFFFF");
        Assertions.assertEquals(white, sprite.getColor());

        Assertions.assertNull(sprite.getBackgroundColor());
        Assertions.assertFalse(sprite.isBold());
        Assertions.assertFalse(sprite.isItalic());
    }

    @Test
    void testConstructorWithHexString() {
        // Act
        // Testa a conversão de String para TextColor
        Sprite sprite = new Sprite("@", "#FF0000"); // Vermelho

        // Assert
        TextColor red = TextColor.Factory.fromString("#FF0000");

        Assertions.assertEquals("@", sprite.getSymbol());
        Assertions.assertEquals(red, sprite.getColor());
        Assertions.assertNull(sprite.getBackgroundColor());
    }

    @Test
    void testConstructorWithTextColorObject() {
        // Arrange
        TextColor blue = TextColor.ANSI.BLUE;

        // Act
        Sprite sprite = new Sprite("P", blue);

        // Assert
        Assertions.assertEquals("P", sprite.getSymbol());
        Assertions.assertEquals(blue, sprite.getColor());
    }

    @Test
    void testFullConstructorWithHexAndEffects() {
        // Arrange
        String foreHex = "#00FF00"; // Verde
        TextColor backColor = TextColor.ANSI.BLACK;

        // Act
        Sprite sprite = new Sprite("Z", foreHex, backColor, true, true);

        // Assert
        TextColor green = TextColor.Factory.fromString("#00FF00");

        Assertions.assertEquals("Z", sprite.getSymbol());
        Assertions.assertEquals(green, sprite.getColor());
        Assertions.assertEquals(backColor, sprite.getBackgroundColor());
        Assertions.assertTrue(sprite.isBold());
        Assertions.assertTrue(sprite.isItalic());
    }

    @Test
    void testSetters() {
        // Arrange
        Sprite sprite = new Sprite();
        TextColor newColor = TextColor.ANSI.MAGENTA;
        TextColor newBg = TextColor.ANSI.YELLOW;

        // Act
        sprite.setSymbol("K");
        sprite.setColor(newColor);
        sprite.setBackgroundColor(newBg);
        sprite.setBold(true);
        sprite.setItalic(true);

        // Assert
        Assertions.assertEquals("K", sprite.getSymbol());
        Assertions.assertEquals(newColor, sprite.getColor());
        Assertions.assertEquals(newBg, sprite.getBackgroundColor());
        Assertions.assertTrue(sprite.isBold());
        Assertions.assertTrue(sprite.isItalic());
    }
}