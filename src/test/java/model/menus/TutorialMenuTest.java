package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TutorialMenuTest {

    @Test
    void testMenuTitle() {
        TutorialMenu menu = new TutorialMenu();


        assertEquals(6, menu.getTitle().size());
    }

    @Test
    void testInstructionsContent() {
        TutorialMenu menu = new TutorialMenu();
        List<String> instructions = menu.getInstructions();


        assertNotNull(instructions);


        assertEquals(20, instructions.size());


        assertEquals("How to Play:", instructions.get(0));


        assertEquals("Good Luck!", instructions.get(19));


        assertTrue(instructions.contains("2. Press 'Z' to Attack the Enemies."));
    }

    @Test
    void testOptionsInitialization() {
        TutorialMenu menu = new TutorialMenu();

        assertEquals(1, menu.getOptions().size());
        assertEquals("EXIT", menu.getOptions().get(0).getName());
    }

    @Test
    void testButtonColors() {
        TutorialMenu menu = new TutorialMenu();
        OptionButton exitButton = menu.getOptions().get(0);


        assertEquals(TextColor.ANSI.WHITE, exitButton.getColor());
        assertEquals(TextColor.ANSI.GREEN, exitButton.getSelectedColor());
    }

    @Test
    void testInitialSelection() {
        TutorialMenu menu = new TutorialMenu();

        assertEquals(0, menu.getSelectedButtonIndex());
        assertEquals("EXIT", menu.getSelectedButton().getName());
    }
}