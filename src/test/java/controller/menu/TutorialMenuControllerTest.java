package controller.menu;

import controller.menus.TutorialMenuController;
import game.Game;
import model.enums.Command;
import model.menus.TutorialMenu;
import states.menus.TitleMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TutorialMenuControllerTest {

    private TutorialMenuController controller;

    @Mock
    private TutorialMenu tutorialMenuMock;

    @Mock
    private Game gameMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new TutorialMenuController(tutorialMenuMock);
    }

    @Test
    void testReturnToTitleMenuWithSelect() {
        // Cenário: Jogador carrega em SELECT/ENTER
        controller.update(gameMock, Command.SELECT);

        // Deve voltar para o Menu Principal
        verify(gameMock).setState(any(TitleMenuState.class));
    }

    @Test
    void testReturnToTitleMenuWithBack() {
        // Cenário: Jogador carrega em BACK/ESC
        controller.update(gameMock, Command.BACK);

        // Deve voltar para o Menu Principal
        verify(gameMock).setState(any(TitleMenuState.class));
    }

    @Test
    void testForceCloseGame() {
        // Cenário: Jogador fecha a janela
        controller.update(gameMock, Command.FORCE_CLOSE_GAME);

        // O estado deve passar a null para terminar o loop do jogo
        verify(gameMock).setState(null);
    }

    @Test
    void testIgnoredCommands() {
        // Cenário: Jogador carrega em setas (não fazem nada neste menu)
        controller.update(gameMock, Command.UP);
        controller.update(gameMock, Command.DOWN);

        // O estado do jogo NÃO deve mudar
        verify(gameMock, never()).setState(any());
    }
}