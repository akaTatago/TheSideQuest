package controller.saves;

import controller.saves.SelectSaveController;
import game.Game;
import model.enums.Command;
import model.menus.OptionButton;
import model.menus.saves.SelectSave;
import states.saves.LoadSaveState;
import states.saves.NewSaveState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SelectSaveControllerTest {

    @Mock
    private SelectSave modelMock;
    @Mock
    private Game gameMock;
    @Mock
    private OptionButton buttonMock;

    private SelectSaveController controller;

    @BeforeEach
    void setUp() {

        lenient().when(modelMock.getSelectedButton()).thenReturn(buttonMock);

        controller = new SelectSaveController(modelMock);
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
    void testSelectUnselectableButton() {

        when(buttonMock.isSelectable()).thenReturn(false);


        controller.update(gameMock, Command.SELECT);


        verify(buttonMock, never()).getName();
        verify(gameMock, never()).setState(any());
        verify(gameMock, never()).goToPreviousState();
    }

    @Test
    void testSelectNewSave() {

        when(buttonMock.isSelectable()).thenReturn(true);
        when(buttonMock.getName()).thenReturn("NEW SAVE");


        controller.update(gameMock, Command.SELECT);


        verify(gameMock).setState(any(NewSaveState.class));
    }

    @Test
    void testSelectLoadSave() {

        when(buttonMock.isSelectable()).thenReturn(true);
        when(buttonMock.getName()).thenReturn("LOAD SAVE");


        controller.update(gameMock, Command.SELECT);

        verify(gameMock).setState(any(LoadSaveState.class));
    }

    @Test
    void testSelectGoBack() {

        when(buttonMock.isSelectable()).thenReturn(true);
        when(buttonMock.getName()).thenReturn("GO BACK");


        controller.update(gameMock, Command.SELECT);


        verify(gameMock).goToPreviousState();
        verify(gameMock, never()).setState(any());
    }
}