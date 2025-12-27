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
        // Configuramos o mock para devolver sempre o botão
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
        // O comando CLOSE_GAME neste menu serve para "Voltar" (cancelar o fecho)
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
        // Arrange
        when(buttonMock.isSelectable()).thenReturn(false);

        // Act
        controller.update(gameMock, Command.SELECT);

        // Assert
        verify(buttonMock, never()).getName(); // Não verifica o nome
        verify(gameMock, never()).goToPreviousState(); // Não faz nada
        verify(gameMock, never()).setState(any());
    }

    @Test
    void testSelectOptionNo() {
        // Arrange
        when(buttonMock.isSelectable()).thenReturn(true);
        // O código procura por "NO" (ex: "NO, GO BACK")
        when(buttonMock.getName()).thenReturn("NO, GO BACK");

        // Act
        controller.update(gameMock, Command.SELECT);

        // Assert
        verify(gameMock).goToPreviousState(); // Deve voltar ao jogo
        verify(gameMock, never()).setState(null); // Não deve fechar o jogo
    }

    @Test
    void testSelectOptionQuitWithoutSaving() {
        // Arrange
        when(buttonMock.isSelectable()).thenReturn(true);
        // O código procura por "WITHOUT" (ex: "QUIT WITHOUT SAVING")
        when(buttonMock.getName()).thenReturn("QUIT WITHOUT SAVING");

        // Act
        controller.update(gameMock, Command.SELECT);

        // Assert
        // setState(null) significa fechar o loop do jogo
        verify(gameMock).setState(null);

        // Garante que não voltou para trás
        verify(gameMock, never()).goToPreviousState();
    }

    /* OBSERVAÇÃO:
     Não testamos aqui o caso "AND" (Quit AND Save) nem o "FORCE_CLOSE_GAME".
     Porquê?
     Porque o teu controlador faz: 'new SavesParser()' e 'parser.writeSave()'.
     Isso tentaria criar ficheiros reais no disco durante o teste, o que causaria erros.
    */
}