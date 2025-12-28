package controller.menu;

import controller.menus.TitleMenuController;
import game.GUI;
import game.Game;
import model.menus.OptionButton;
import model.enums.Command;
import model.menus.TitleMenu;
import states.menus.TutorialMenuState;
import states.saves.SelectSaveState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TitleMenuControllerTest {

    private TitleMenuController controller;

    @Mock
    private TitleMenu titleMenuMock;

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


        when(titleMenuMock.getSelectedButton()).thenReturn(buttonMock);

        controller = new TitleMenuController(titleMenuMock);
    }

    @Test
    void testNavigateUp() {
        controller.update(gameMock, Command.UP);
        verify(titleMenuMock).setSelectedButtonPrevious();
    }

    @Test
    void testNavigateDown() {
        controller.update(gameMock, Command.DOWN);
        verify(titleMenuMock).setSelectedButtonNext();
    }

    @Test
    void testCloseGameCommand() {

        controller.update(gameMock, Command.CLOSE_GAME);


        verify(gameMock).setState(null);
    }

    @Test
    void testSelectStart() {

        when(buttonMock.getName()).thenReturn("START");

        controller.update(gameMock, Command.SELECT);


        verify(gameMock).setState(any(SelectSaveState.class));
    }

    @Test
    void testSelectTutorial() {

        when(buttonMock.getName()).thenReturn("TUTORIAL");

        controller.update(gameMock, Command.SELECT);


        verify(gameMock).setState(any(TutorialMenuState.class));
    }

    @Test
    void testSelectExit() {

        when(buttonMock.getName()).thenReturn("EXIT");

        controller.update(gameMock, Command.SELECT);

        verify(gameMock).setState(null);
    }
}