package controller.menu;

import controller.menus.QuestsLogController;
import game.Game;
import model.enums.Command;
import model.menus.QuestsLog;
import model.world.World;
import states.saves.SaveBeforeCloseState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class QuestsLogControllerTest {

    private QuestsLogController controller;

    @Mock
    private QuestsLog questsLogMock;

    @Mock
    private World worldMock;

    @Mock
    private Game gameMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new QuestsLogController(questsLogMock, worldMock);
    }

    @Test
    void testNavigateUp() {
        controller.update(gameMock, Command.UP);
        verify(questsLogMock, times(1)).setSelectedButtonPrevious();
    }

    @Test
    void testNavigateDown() {
        controller.update(gameMock, Command.DOWN);
        verify(questsLogMock, times(1)).setSelectedButtonNext();
    }

    @Test
    void testSelectExitButton() {
        // Simular que o botão de "Exit" está selecionado
        when(questsLogMock.isExitSelected()).thenReturn(true);

        controller.update(gameMock, Command.SELECT);

        // Deve voltar ao estado anterior
        verify(gameMock, times(1)).goToPreviousState();
    }

    @Test
    void testSelectOtherButton() {
        // Simular que NÃO é o botão de sair (ex: é um item da lista)
        when(questsLogMock.isExitSelected()).thenReturn(false);

        controller.update(gameMock, Command.SELECT);

        // Não deve fazer nada (não volta para trás)
        verify(gameMock, never()).goToPreviousState();
    }

    @Test
    void testGoBack() {
        controller.update(gameMock, Command.BACK);
        verify(gameMock, times(1)).goToPreviousState();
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