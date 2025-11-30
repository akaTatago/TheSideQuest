import com.googlecode.lanterna.TextColor;
import model.elements.Sprite;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SpriteTest {

    @Test
    void testDefaultConstructor() {
        Sprite sprite = new Sprite();

        assertEquals("#", sprite.getSymbol());
        assertEquals(TextColor.Factory.fromString("#FFFFFF"), sprite.getColor());
        assertNull(sprite.getBackgroundColor());
        assertFalse(sprite.isBold());
        assertFalse(sprite.isItalic());
    }

    @Test
    void testConstructorWithParameters() {
        Sprite sprite = new Sprite("X", "#FF0000");

        assertEquals("X", sprite.getSymbol());
        assertEquals(TextColor.Factory.fromString("#FF0000"), sprite.getColor());
        assertNull(sprite.getBackgroundColor());
        assertFalse(sprite.isBold());
        assertFalse(sprite.isItalic());
    }

    @Test
    void testSettersAndGetters() {
        Sprite sprite = new Sprite();

        // testa símbolo
        sprite.setSymbol("@");
        assertEquals("@", sprite.getSymbol());

        // testa cor
        TextColor newColor = TextColor.Factory.fromString("#00FF00");
        sprite.setColor(newColor);
        assertEquals(newColor, sprite.getColor());

        // testa cor de fundo
        TextColor bgColor = TextColor.Factory.fromString("#0000FF");
        sprite.setBackgroundColor(bgColor);
        assertEquals(bgColor, sprite.getBackgroundColor());

        // testa bold e italic
        sprite.setBold(true);
        sprite.setItalic(true);
        assertTrue(sprite.isBold());
        assertTrue(sprite.isItalic());
    }
}
