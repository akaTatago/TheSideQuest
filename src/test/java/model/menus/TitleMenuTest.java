package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TitleMenuTest {

    @Test
    void testTitleAsciiArt() {

        TitleMenu menu = new TitleMenu();


        assertEquals(6, menu.getTitle().size());

        assertFalse(menu.getTitle().get(0).isEmpty());
    }

    @Test
    void testOptionsInitialization() {

        TitleMenu menu = new TitleMenu();


        assertEquals(3, menu.getOptions().size());


        assertEquals("START", menu.getOptions().get(0).getName());
        assertEquals("EXIT", menu.getOptions().get(1).getName());
        assertEquals("TUTORIAL", menu.getOptions().get(2).getName());
    }

    @Test
    void testButtonColors() {

        TitleMenu menu = new TitleMenu();
        OptionButton startButton = menu.getOptions().get(0);


        assertEquals(TextColor.ANSI.WHITE, startButton.getColor());
        assertEquals(TextColor.ANSI.GREEN, startButton.getSelectedColor());
    }

    @Test
    void testInitialSelection() {

        TitleMenu menu = new TitleMenu();


        assertEquals(0, menu.getSelectedButtonIndex());
        assertEquals("START", menu.getSelectedButton().getName());
    }
}