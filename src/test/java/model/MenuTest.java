package model;

import model.enums.Command;
import model.menus.Menu;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class MenuTest {

    // Testing class that extends abstract class Menu
    static class TestMenu extends Menu {
        TestMenu(List<OptionButton> options, OptionButton selected) {
            this.options = options;
            this.selectedButton = selected;
        }

        @Override
        public void update(Game game, Command command) {}
    }

    @Test
    void testGetOptions() {
        OptionButton b1 = mock(OptionButton.class);
        OptionButton b2 = mock(OptionButton.class);

        List<OptionButton> options = List.of(b1, b2);
        Menu menu = new TestMenu(options, b1);

        assertEquals(options, menu.getOptions());
    }

    @Test
    void testGetSelectedButton() {
        OptionButton selected = mock(OptionButton.class);
        Menu menu = new TestMenu(List.of(selected), selected);

        assertEquals(selected, menu.getSelectedButton());
    }
}
