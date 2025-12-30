package controller.menu;

import controller.menus.PauseMenuController;
import game.GUI;
import game.Game;
import model.menus.OptionButton;
import model.enums.Command;
import model.menus.PauseMenu;
import model.world.World;
import states.PlayingState;
import states.saves.SaveBeforeCloseState;
import states.saves.SaveBeforeMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.TerminalSize;
import model.world.elements.player.PlayerCharacter;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PauseMenuControllerTest {

    private PauseMenuController controller;

    @Mock
    private PauseMenu menuMock;

    @Mock
    private Game gameMock;

    @Mock
    private World worldMock;

    @Mock
    private GUI guiMock;

    @Mock
    private OptionButton buttonMock;

    @Mock
    private Screen screenMock;


    @Mock
    private PlayerCharacter playerMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);


        when(gameMock.getGui()).thenReturn(guiMock);
        when(guiMock.getScreen()).thenReturn(screenMock);
        when(screenMock.getTerminalSize()).thenReturn(new TerminalSize(50, 50));

        when(menuMock.getSelectedButton()).thenReturn(buttonMock);


        when(worldMock.getPlayer()).thenReturn(playerMock);

        when(playerMock.getHealth()).thenReturn(100);

        controller = new PauseMenuController(menuMock, worldMock);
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
    void testGoBack() {
        // Keys associated with the command BACK should make the game go to the previous state
        controller.update(gameMock, Command.BACK);
        verify(gameMock, times(1)).goToPreviousState();
    }

    @Test
    void testSelectResume() {

        when(buttonMock.getName()).thenReturn("RESUME");

        controller.update(gameMock, Command.SELECT);

        verify(gameMock).setState(any(PlayingState.class));
    }

    @Test
    void testSelectTitleMenu() {

        when(buttonMock.getName()).thenReturn("TITLE MENU");

        controller.update(gameMock, Command.SELECT);


        verify(gameMock).setState(any(SaveBeforeMenuState.class));
    }

    @Test
    void testSelectExitButton() {

        when(buttonMock.getName()).thenReturn("EXIT");

        controller.update(gameMock, Command.SELECT);

        verify(gameMock).setState(any(SaveBeforeCloseState.class));
    }

    @Test
    void testForceCloseGame() {

        controller.update(gameMock, Command.CLOSE_GAME);


        verify(gameMock).setState(any(SaveBeforeCloseState.class));
    }

    @Test
    void testSelectSaveAndExit() {


        when(buttonMock.getName()).thenReturn("SAVE AND EXIT");

        try {
            controller.update(gameMock, Command.SELECT);
        } catch (RuntimeException e) {

        }

        verify(gameMock).getSave();
    }
}