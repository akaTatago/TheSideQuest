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

        // 1. Configurar o GUI (Obrigatório porque o controller chama game.getGui())
        when(gameMock.getGui()).thenReturn(guiMock);
        // Os valores não interessam muito, desde que não dê erro
        when(guiMock.getColumns()).thenReturn(80);
        when(guiMock.getRows()).thenReturn(24);

        // 2. Configurar o Menu para devolver o botão mockado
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
        // Testar comando direto de fechar
        controller.update(gameMock, Command.CLOSE_GAME);

        // Deve definir o estado como null para fechar o loop do jogo
        verify(gameMock).setState(null);
    }

    @Test
    void testSelectStart() {
        // Cenário: Botão "START" selecionado
        when(buttonMock.getName()).thenReturn("START");

        controller.update(gameMock, Command.SELECT);

        // Deve mudar para o estado SelectSaveState
        verify(gameMock).setState(any(SelectSaveState.class));
    }

    @Test
    void testSelectTutorial() {
        // Cenário: Botão "TUTORIAL" selecionado
        when(buttonMock.getName()).thenReturn("TUTORIAL");

        controller.update(gameMock, Command.SELECT);

        // Deve mudar para o estado TutorialMenuState
        verify(gameMock).setState(any(TutorialMenuState.class));
    }

    @Test
    void testSelectExit() {
        // Cenário: Botão "EXIT" selecionado
        when(buttonMock.getName()).thenReturn("EXIT");

        controller.update(gameMock, Command.SELECT);

        // Deve fechar o jogo (state = null)
        verify(gameMock).setState(null);
    }
}