package controller.saves;

import controller.saves.LoadSaveController;
import game.Game;
import model.enums.Command;
import model.menus.OptionButton; // <--- A classe que faltava
import model.menus.saves.LoadSave;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoadSaveControllerTest {

    @Mock
    private LoadSave modelMock;
    @Mock
    private Game gameMock;


    @Mock
    private OptionButton buttonMock;

    private LoadSaveController controller;

    @BeforeEach
    void setUp() {

        lenient().when(modelMock.getSelectedButton()).thenReturn(buttonMock);

        controller = new LoadSaveController(modelMock);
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
    void testCloseGame() {
        controller.update(gameMock, Command.CLOSE_GAME);
        verify(gameMock).setState(null);
    }

    @Test
    void testBackCommand() {
        controller.update(gameMock, Command.BACK);
        verify(gameMock).goToPreviousState();
    }

    @Test
    void testSelectWhenButtonIsNotSelectable() {

        when(buttonMock.isSelectable()).thenReturn(false);

        controller.update(gameMock, Command.SELECT);

        verify(buttonMock).isSelectable();

        verify(buttonMock, never()).getName();
        verify(gameMock, never()).goToPreviousState();
        verify(gameMock, never()).setState(any());
    }

    @Test
    void testSelectGoBackButton() {

        when(buttonMock.isSelectable()).thenReturn(true);

        when(buttonMock.getName()).thenReturn("GO BACK");

        controller.update(gameMock, Command.SELECT);

        verify(gameMock).goToPreviousState();

        verify(gameMock, never()).setSave(any());
    }
}