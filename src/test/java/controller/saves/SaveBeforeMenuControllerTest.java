package controller.saves;

import controller.saves.SaveBeforeMenuController;
import game.Game;
import model.enums.Command;
import model.menus.OptionButton; // A classe que descobrimos
import model.menus.saves.SaveBeforeMenu;
import states.menus.TitleMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SaveBeforeMenuControllerTest {

    @Mock
    private SaveBeforeMenu modelMock;
    @Mock
    private Game gameMock;
    @Mock
    private OptionButton buttonMock;

    private SaveBeforeMenuController controller;

    @BeforeEach
    void setUp() {
        // Mock padrão do botão
        lenient().when(modelMock.getSelectedButton()).thenReturn(buttonMock);

        controller = new SaveBeforeMenuController(modelMock);
    }

    @Test
    void testMoveDown() {
        controller.update(gameMock, Command.DOWN);
        verify(modelMock).setSelectedButtonNext();
    }

    @Test
    void testMoveUp() {
        controller.update(gameMock, Command.UP);
        verify(modelMock).setSelectedButtonPrevious();
    }

    @Test
    void testCloseGameGoesBack() {
        controller.update(gameMock, Command.CLOSE_GAME);
        verify(gameMock).goToPreviousState();
    }

    @Test
    void testBackGoesBack() {
        controller.update(gameMock, Command.BACK);
        verify(gameMock).goToPreviousState();
    }

    @Test
    void testSelectUnselectable() {
        // Arrange
        when(buttonMock.isSelectable()).thenReturn(false);

        // Act
        controller.update(gameMock, Command.SELECT);

        // Assert
        verify(buttonMock, never()).getName();
        verify(gameMock, never()).goToPreviousState();
        verify(gameMock, never()).setState(any());
    }

    @Test
    void testSelectOptionNo() {
        // Arrange
        when(buttonMock.isSelectable()).thenReturn(true);
        // Simula botão "NO" (ex: "NO, STAY HERE")
        when(buttonMock.getName()).thenReturn("NO, STAY HERE");

        // Act
        controller.update(gameMock, Command.SELECT);

        // Assert
        verify(gameMock).goToPreviousState(); // Volta ao jogo
        verify(gameMock, never()).setState(any());
    }

    @Test
    void testSelectOptionLeaveWithoutSaving() {
        // Arrange
        when(buttonMock.isSelectable()).thenReturn(true);
        // Simula botão "WITHOUT" (ex: "LEAVE WITHOUT SAVING")
        when(buttonMock.getName()).thenReturn("LEAVE WITHOUT SAVING");

        // Act
        controller.update(gameMock, Command.SELECT);

        // Assert
        // Verifica se mudou para o TitleMenuState
        verify(gameMock).setState(any(TitleMenuState.class));

        // Garante que não voltou para trás
        verify(gameMock, never()).goToPreviousState();
    }
}