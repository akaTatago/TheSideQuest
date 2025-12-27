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
    private OptionButton buttonMock; // Mock para simular o botão selecionado

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Configurar o menu para devolver um botão mockado quando pedirmos o selecionado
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
        // Testar a tecla BACK (Esc)
        controller.update(gameMock, Command.BACK);
        verify(gameMock, times(1)).goToPreviousState();
    }

    @Test
    void testSelectGoBackOption() {
        // Cenário: O botão selecionado chama-se "GO BACK"
        when(buttonMock.getName()).thenReturn("GO BACK");

        controller.update(gameMock, Command.SELECT);

        // Deve voltar ao estado anterior
        verify(gameMock, times(1)).goToPreviousState();
    }

    @Test
    void testSelectOtherOption() {
        // Cenário: O botão selecionado é um item (ex: "SWORD") e não "GO BACK"
        when(buttonMock.getName()).thenReturn("SWORD");

        controller.update(gameMock, Command.SELECT);

        // NUNCA deve voltar ao estado anterior (apenas selecionou um item)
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