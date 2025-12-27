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
    private OptionButton buttonMock; // Mockamos o botão para não depender da classe real

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // 1. Configurar o GUI Mock
        // O teu controlador chama game.getGui().getColumns(), por isso temos de ensinar o Mock a responder
        when(gameMock.getGui()).thenReturn(guiMock);
        when(guiMock.getColumns()).thenReturn(80); // Valor fictício
        when(guiMock.getRows()).thenReturn(24);    // Valor fictício

        // 2. Configurar o Menu para devolver o nosso Botão Mock
        when(menuMock.getSelectedButton()).thenReturn(buttonMock);

        controller = new GameOverMenuController(menuMock);
    }

    @Test
    void testNavigateDown() {
        controller.update(gameMock, Command.DOWN);
        // Verifica se o método do menu foi chamado
        verify(menuMock, times(1)).setSelectedButtonNext();
    }

    @Test
    void testNavigateUp() {
        controller.update(gameMock, Command.UP);
        verify(menuMock, times(1)).setSelectedButtonPrevious();
    }

    @Test
    void testSelectLoadSave() {
        // Ensinar o botão mock a dizer que se chama "LOAD SAVE"
        when(buttonMock.getName()).thenReturn("LOAD SAVE");

        controller.update(gameMock, Command.SELECT);

        // Verifica se mudou para o LoadSaveState
        verify(gameMock).setState(any(LoadSaveState.class));
        // Garante que não fechou o jogo por engano
        verify(gameMock, never()).setState(null);
    }

    @Test
    void testSelectTitleMenu() {
        // Ensinar o botão mock a dizer que se chama "TITLE MENU"
        when(buttonMock.getName()).thenReturn("TITLE MENU");

        controller.update(gameMock, Command.SELECT);

        // Verifica se mudou para o TitleMenuState
        verify(gameMock).setState(any(TitleMenuState.class));
    }

    @Test
    void testSelectExit() {
        // Ensinar o botão mock a dizer que se chama "EXIT"
        when(buttonMock.getName()).thenReturn("EXIT");

        controller.update(gameMock, Command.SELECT);

        // Verifica se o estado passou a null (fechar jogo)
        verify(gameMock).setState(null);
    }

    @Test
    void testForceCloseGame() {
        controller.update(gameMock, Command.FORCE_CLOSE_GAME);
        verify(gameMock).setState(null);
    }

    @Test
    void testSelectUnknownButtonDoesNothing() {
        // Se o botão tiver um nome estranho, nada deve acontecer
        when(buttonMock.getName()).thenReturn("BANANA");

        controller.update(gameMock, Command.SELECT);

        // Verifica que o setState NUNCA foi chamado
        verify(gameMock, never()).setState(any());
    }
}