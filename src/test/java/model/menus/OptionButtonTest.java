package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OptionButtonTest {

    @Test
    void testConstructorWithDefaultSelectable() {

        OptionButton button = new OptionButton("Start", TextColor.ANSI.WHITE, TextColor.ANSI.RED);


        assertEquals("Start", button.getName());
        assertEquals(TextColor.ANSI.WHITE, button.getColor());
        assertEquals(TextColor.ANSI.RED, button.getSelectedColor());


        assertTrue(button.isSelectable());
    }

    @Test
    void testConstructorWithCustomSelectable() {

        OptionButton button = new OptionButton("Load", TextColor.ANSI.BLUE, TextColor.ANSI.GREEN, false);


        assertEquals("Load", button.getName());
        assertFalse(button.isSelectable());
    }

    @Test
    void testSetSelectable() {

        OptionButton button = new OptionButton("Exit", TextColor.ANSI.WHITE, TextColor.ANSI.RED);
        assertTrue(button.isSelectable());


        button.setSelectable(false);


        assertFalse(button.isSelectable());


        button.setSelectable(true);
        assertTrue(button.isSelectable());
    }
}