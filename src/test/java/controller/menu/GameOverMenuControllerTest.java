package controller.menu;

import controller.menus.GameOverMenuController;
import game.GUI;
import game.Game;
import model.menus.OptionButton;
import model.enums.Command;
import model.menus.GameOverMenu;
import states.menus.TitleMenuState;
import states.saves.LoadSaveState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class GameOverMenuControllerTest {

    private GameOverMenuController controller;

    @Mock
    private GameOverMenu menuMock;

    @Mock
    private Game gameMock;

    @Mock
    private GUI guiMock;

    @Mock
    private OptionButton buttonMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);


        when(gameMock.getGui()).thenReturn(guiMock);
        when(guiMock.getColumns()).thenReturn(80);
        when(guiMock.getRows()).thenReturn(24);


        when(menuMock.getSelectedButton()).thenReturn(buttonMock);

        controller = new GameOverMenuController(menuMock);
    }

    @Test
    void testNavigateDown() {
        controller.update(gameMock, Command.DOWN);

        verify(menuMock, times(1)).setSelectedButtonNext();
    }

    @Test
    void testNavigateUp() {
        controller.update(gameMock, Command.UP);
        verify(menuMock, times(1)).setSelectedButtonPrevious();
    }

    @Test
    void testSelectLoadSave() {

        when(buttonMock.getName()).thenReturn("LOAD SAVE");

        controller.update(gameMock, Command.SELECT);


        verify(gameMock).setState(any(LoadSaveState.class));

        verify(gameMock, never()).setState(null);
    }

    @Test
    void testSelectTitleMenu() {

        when(buttonMock.getName()).thenReturn("TITLE MENU");

        controller.update(gameMock, Command.SELECT);

        verify(gameMock).setState(any(TitleMenuState.class));
    }

    @Test
    void testSelectExit() {

        when(buttonMock.getName()).thenReturn("EXIT");

        controller.update(gameMock, Command.SELECT);

        verify(gameMock).setState(null);
    }

    @Test
    void testForceCloseGame() {
        controller.update(gameMock, Command.FORCE_CLOSE_GAME);
        verify(gameMock).setState(null);
    }

    @Test
    void testSelectUnknownButtonDoesNothing() {

        when(buttonMock.getName()).thenReturn("BANANA");

        controller.update(gameMock, Command.SELECT);

        verify(gameMock, never()).setState(any());
    }
}