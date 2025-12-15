package model;

import model.enums.Command;
import model.menus.TitleMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TitleMenuTest {

    private TitleMenu menu;
    private Game game;

    @BeforeEach
    void setup() {
        menu = new TitleMenu();
        game = mock(Game.class);
    }

    // Test constructors
    @Test
    void testConstructorInitializesTwoOptions() {
        assertEquals(2, menu.getOptions().size());
    }

    @Test
    void testConstructorSelectsFirstOption() {
        assertEquals(menu.getOptions().getFirst(), menu.getSelectedButton());
    }
    //end of constructors tests

    // Test navigation
    @Test
    void testSelectSecondOpt() {
        menu.update(game, Command.DOWN);

        assertEquals(menu.getOptions().get(1), menu.getSelectedButton());
    }

    @Test
    void testNoOverflowUp() { // "overflow"
        menu.update(game, Command.UP); // should stay on first opt.

        assertEquals(menu.getOptions().getFirst(), menu.getSelectedButton());
    }

    @Test
    void testNoOverflowDown() {
        menu.update(game, Command.DOWN); // selects second
        menu.update(game, Command.DOWN); // should stay on second

        assertEquals(menu.getOptions().get(1), menu.getSelectedButton());
    }

    @Test
    void testSelectFirst() {
        menu.update(game, Command.DOWN); // selects second
        menu.update(game, Command.UP);   // goes 'back' to first opt.

        assertEquals(menu.getOptions().getFirst(), menu.getSelectedButton());
    }
    //end of navigation tests

    // Test exit behaviour
    @Test
    void testCloseGameSetsGameStateToNull() {
        menu.update(game, Command.CLOSE_GAME);

        verify(game).setState(null);
    }

    @Test
    void testOtherCommandsDoNotExitGame() {
        menu.update(game, Command.DOWN);
        menu.update(game, Command.UP);

        verify(game, never()).setState(any());
    }
    //end of exit behaviour tests
}
