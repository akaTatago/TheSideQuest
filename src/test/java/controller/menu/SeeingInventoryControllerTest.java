package controller.menu;

import controller.menus.SeeingInventoryController;
import game.Game;
import model.menus.OptionButton;
import model.enums.Command;
import model.menus.SeeingInventory;
import model.world.World;
import states.saves.SaveBeforeCloseState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class SeeingInventoryControllerTest {

    private SeeingInventoryController controller;

    @Mock
    private SeeingInventory inventoryMenuMock;

    @Mock
    private World worldMock;

    @Mock
    private Game gameMock;

    @Mock
    private OptionButton buttonMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);


        when(inventoryMenuMock.getSelectedButton()).thenReturn(buttonMock);

        controller = new SeeingInventoryController(inventoryMenuMock, worldMock);
    }

    @Test
    void testNavigateDown() {
        controller.update(gameMock, Command.DOWN);
        verify(inventoryMenuMock, times(1)).setSelectedButtonNext();
    }

    @Test
    void testNavigateUp() {
        controller.update(gameMock, Command.UP);
        verify(inventoryMenuMock, times(1)).setSelectedButtonPrevious();
    }

    @Test
    void testGoBackCommand() {

        controller.update(gameMock, Command.BACK);
        verify(gameMock, times(1)).goToPreviousState();
    }

    @Test
    void testSelectGoBackOption() {

        when(buttonMock.getName()).thenReturn("GO BACK");

        controller.update(gameMock, Command.SELECT);

        verify(gameMock, times(1)).goToPreviousState();
    }

    @Test
    void testSelectOtherOption() {

        when(buttonMock.getName()).thenReturn("SWORD");

        controller.update(gameMock, Command.SELECT);

        verify(gameMock, never()).goToPreviousState();
    }

    @Test
    void testCloseGame() {
        controller.update(gameMock, Command.CLOSE_GAME);
        verify(gameMock).setState(any(SaveBeforeCloseState.class));
    }

    @Test
    void testForceCloseGame() {
        controller.update(gameMock, Command.FORCE_CLOSE_GAME);
        verify(gameMock).setState(any(SaveBeforeCloseState.class));
    }
}