package controller.saves;

import controller.saves.SaveBeforeCloseController;
import game.Game;
import model.enums.Command;
import model.menus.OptionButton; // Usando a classe que descobrimos antes
import model.menus.saves.SaveBeforeClose;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SaveBeforeCloseControllerTest {

    @Mock
    private SaveBeforeClose modelMock;
    @Mock
    private Game gameMock;
    @Mock
    private OptionButton buttonMock;

    private SaveBeforeCloseController controller;

    @BeforeEach
    void setUp() {

        lenient().when(modelMock.getSelectedButton()).thenReturn(buttonMock);

        controller = new SaveBeforeCloseController(modelMock);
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
    void testCloseGameCommandGoesBack() {

        controller.update(gameMock, Command.CLOSE_GAME);
        verify(gameMock).goToPreviousState();
    }

    @Test
    void testBackCommandGoesBack() {
        controller.update(gameMock, Command.BACK);
        verify(gameMock).goToPreviousState();
    }

    @Test
    void testSelectUnselectableButton() {

        when(buttonMock.isSelectable()).thenReturn(false);


        controller.update(gameMock, Command.SELECT);


        verify(buttonMock, never()).getName();
        verify(gameMock, never()).goToPreviousState();
        verify(gameMock, never()).setState(any());
    }

    @Test
    void testSelectOptionNo() {

        when(buttonMock.isSelectable()).thenReturn(true);

        when(buttonMock.getName()).thenReturn("NO, GO BACK");


        controller.update(gameMock, Command.SELECT);


        verify(gameMock).goToPreviousState();
        verify(gameMock, never()).setState(null);
    }

    @Test
    void testSelectOptionQuitWithoutSaving() {

        when(buttonMock.isSelectable()).thenReturn(true);

        when(buttonMock.getName()).thenReturn("QUIT WITHOUT SAVING");


        controller.update(gameMock, Command.SELECT);


        verify(gameMock).setState(null);


        verify(gameMock, never()).goToPreviousState();
    }

}