package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PauseMenuTest {

    @Test
    void testMenuInitialization() {
        PauseMenu menu = new PauseMenu();


        assertEquals(4, menu.getOptions().size());


        assertEquals("P A U S E D", menu.getTitle().get(0));
    }

    @Test
    void testButtonLabelsAndOrder() {
        PauseMenu menu = new PauseMenu();


        assertEquals("RESUME", menu.getOptions().get(0).getName());
        assertEquals("TITLE MENU", menu.getOptions().get(1).getName());
        assertEquals("SAVE AND EXIT", menu.getOptions().get(2).getName());
        assertEquals("EXIT", menu.getOptions().get(3).getName());
    }

    @Test
    void testButtonColors() {
        PauseMenu menu = new PauseMenu();


        OptionButton firstButton = menu.getOptions().get(0);

        assertEquals(TextColor.ANSI.GREEN, firstButton.getColor());
        assertEquals(TextColor.ANSI.RED, firstButton.getSelectedColor());
    }

    @Test
    void testInitialSelection() {
        PauseMenu menu = new PauseMenu();


        assertEquals(0, menu.getSelectedButtonIndex());


        assertSame(menu.getOptions().get(0), menu.getSelectedButton());
    }
}