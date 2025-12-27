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

    // Agora usamos a classe correta: OptionButton
    @Mock
    private OptionButton buttonMock;

    private LoadSaveController controller;

    @BeforeEach
    void setUp() {
        // Configuramos o modelMock para devolver o nosso botão mockado
        // Usamos lenient() porque nem todos os testes usam o botão (ex: UP/DOWN)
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
        // Arrange
        // Simulamos que o botão (ex: Título) não é selecionável
        when(buttonMock.isSelectable()).thenReturn(false);

        // Act
        controller.update(gameMock, Command.SELECT);

        // Assert
        verify(buttonMock).isSelectable(); // Verificou se podia selecionar

        // Garante que parou ali e não fez mais nada:
        verify(buttonMock, never()).getName();
        verify(gameMock, never()).goToPreviousState();
        verify(gameMock, never()).setState(any());
    }

    @Test
    void testSelectGoBackButton() {
        // Arrange
        // 1. É selecionável
        when(buttonMock.isSelectable()).thenReturn(true);
        // 2. O nome é "GO BACK"
        when(buttonMock.getName()).thenReturn("GO BACK");

        // Act
        controller.update(gameMock, Command.SELECT);

        // Assert
        verify(gameMock).goToPreviousState(); // Volta ao menu anterior

        // Garante que não tentou carregar ficheiros (o que daria erro no teste)
        verify(gameMock, never()).setSave(any());
    }
}