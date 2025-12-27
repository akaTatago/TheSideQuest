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
    private NewSave modelMock; // O modelo (NewSave)
    @Mock
    private Game gameMock;     // O jogo

    private NewSaveController controller;

    @BeforeEach
    void setUp() {
        controller = new NewSaveController(modelMock);
    }

    @Test
    void testBackspaceRemovesChar() {
        // Act
        controller.update(gameMock, Command.BACKSPACE);

        // Assert
        verify(modelMock).removeLastChar();
    }

    @Test
    void testCloseGame() {
        // Act
        controller.update(gameMock, Command.CLOSE_GAME);

        // Assert
        verify(gameMock).setState(null);
    }

    @Test
    void testSelectWithInvalidName() {
        // Arrange
        // Simulamos que o nome escrito NÃO é válido (ex: vazio)
        when(modelMock.isValid()).thenReturn(false);

        // Act
        controller.update(gameMock, Command.SELECT);

        // Assert
        verify(modelMock).isValid(); // Verificou a validade
        verify(modelMock, never()).getName(); // Não tentou ir buscar o nome
        verify(gameMock, never()).setState(any()); // Não mudou o estado do jogo
    }

    // --- TESTES DE ESCRITA (onCharTyped) ---

    @Test
    void testTypeValidCharacters() {
        // Testar Letra
        controller.onCharTyped('a');
        verify(modelMock).addChar('a');

        // Testar Número
        controller.onCharTyped('1');
        verify(modelMock).addChar('1');

        // Testar Underscore
        controller.onCharTyped('_');
        verify(modelMock).addChar('_');

        // Testar Hífen
        controller.onCharTyped('-');
        verify(modelMock).addChar('-');
    }

    @Test
    void testTypeInvalidCharacters() {
        // Act - Tentar escrever caracteres proibidos
        controller.onCharTyped('@');
        controller.onCharTyped(' '); // Espaço
        controller.onCharTyped('?');
        controller.onCharTyped('/');

        // Assert - O addChar NUNCA deve ser chamado para estes caracteres
        // (Nota: como chamámos addChar nos testes anteriores, usamos clearInvocations
        // ou criamos um verify(..., never()) específico para qualquer char)

        // A forma mais limpa neste contexto é verificar que para estes inputs, nada acontece:
        // Resetamos o mock para garantir que contagens anteriores não interferem
        reset(modelMock);

        controller.onCharTyped('?');
        verify(modelMock, never()).addChar(anyChar());

        controller.onCharTyped(' ');
        verify(modelMock, never()).addChar(anyChar());
    }
}