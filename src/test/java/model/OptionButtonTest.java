package model;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OptionButtonTest {
    @Test
    void testConstructor() { // and getters
        String name = " Start ";
        TextColor color = TextColor.ANSI.WHITE;
        TextColor selectedColor = TextColor.ANSI.GREEN;

        OptionButton button = new OptionButton(name, color, selectedColor);

        assertEquals(name, button.getName());
        assertEquals(color, button.getColor());
        assertEquals(selectedColor, button.getSelectedColor());
    }
}
