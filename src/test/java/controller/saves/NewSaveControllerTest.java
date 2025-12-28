package controller.saves;

import controller.saves.NewSaveController;
import game.Game;
import model.enums.Command;
import model.menus.saves.NewSave;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyChar;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NewSaveControllerTest {

    @Mock
    private NewSave modelMock;
    @Mock
    private Game gameMock;
    private NewSaveController controller;

    @BeforeEach
    void setUp() {
        controller = new NewSaveController(modelMock);
    }

    @Test
    void testBackspaceRemovesChar() {
        controller.update(gameMock, Command.BACKSPACE);

        verify(modelMock).removeLastChar();
    }

    @Test
    void testCloseGame() {

        controller.update(gameMock, Command.CLOSE_GAME);

        verify(gameMock).setState(null);
    }

    @Test
    void testSelectWithInvalidName() {

        when(modelMock.isValid()).thenReturn(false);

        controller.update(gameMock, Command.SELECT);


        verify(modelMock).isValid();
        verify(modelMock, never()).getName();
        verify(gameMock, never()).setState(any());
    }


    @Test
    void testTypeValidCharacters() {

        controller.onCharTyped('a');
        verify(modelMock).addChar('a');


        controller.onCharTyped('1');
        verify(modelMock).addChar('1');


        controller.onCharTyped('_');
        verify(modelMock).addChar('_');


        controller.onCharTyped('-');
        verify(modelMock).addChar('-');
    }

    @Test
    void testTypeInvalidCharacters() {

        controller.onCharTyped('@');
        controller.onCharTyped(' ');
        controller.onCharTyped('?');
        controller.onCharTyped('/');

        reset(modelMock);

        controller.onCharTyped('?');
        verify(modelMock, never()).addChar(anyChar());

        controller.onCharTyped(' ');
        verify(modelMock, never()).addChar(anyChar());
    }
}