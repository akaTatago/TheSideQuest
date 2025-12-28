package model.world.elements;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SpriteTest {

    @Test
    void testDefaultConstructor() {

        Sprite sprite = new Sprite();


        Assertions.assertEquals("#", sprite.getSymbol());


        TextColor white = TextColor.Factory.fromString("#FFFFFF");
        Assertions.assertEquals(white, sprite.getColor());

        Assertions.assertNull(sprite.getBackgroundColor());
        Assertions.assertFalse(sprite.isBold());
        Assertions.assertFalse(sprite.isItalic());
    }

    @Test
    void testConstructorWithHexString() {

        Sprite sprite = new Sprite("@", "#FF0000"); // Vermelho


        TextColor red = TextColor.Factory.fromString("#FF0000");

        Assertions.assertEquals("@", sprite.getSymbol());
        Assertions.assertEquals(red, sprite.getColor());
        Assertions.assertNull(sprite.getBackgroundColor());
    }

    @Test
    void testConstructorWithTextColorObject() {

        TextColor blue = TextColor.ANSI.BLUE;


        Sprite sprite = new Sprite("P", blue);


        Assertions.assertEquals("P", sprite.getSymbol());
        Assertions.assertEquals(blue, sprite.getColor());
    }

    @Test
    void testFullConstructorWithHexAndEffects() {

        String foreHex = "#00FF00"; // Verde
        TextColor backColor = TextColor.ANSI.BLACK;


        Sprite sprite = new Sprite("Z", foreHex, backColor, true, true);


        TextColor green = TextColor.Factory.fromString("#00FF00");

        Assertions.assertEquals("Z", sprite.getSymbol());
        Assertions.assertEquals(green, sprite.getColor());
        Assertions.assertEquals(backColor, sprite.getBackgroundColor());
        Assertions.assertTrue(sprite.isBold());
        Assertions.assertTrue(sprite.isItalic());
    }

    @Test
    void testSetters() {

        Sprite sprite = new Sprite();
        TextColor newColor = TextColor.ANSI.MAGENTA;
        TextColor newBg = TextColor.ANSI.YELLOW;

        sprite.setSymbol("K");
        sprite.setColor(newColor);
        sprite.setBackgroundColor(newBg);
        sprite.setBold(true);
        sprite.setItalic(true);

        Assertions.assertEquals("K", sprite.getSymbol());
        Assertions.assertEquals(newColor, sprite.getColor());
        Assertions.assertEquals(newBg, sprite.getBackgroundColor());
        Assertions.assertTrue(sprite.isBold());
        Assertions.assertTrue(sprite.isItalic());
    }
}