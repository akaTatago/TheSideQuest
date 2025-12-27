package controller.menu;

import controller.menus.PauseMenuController;
import game.GUI;
import game.Game;
import model.menus.OptionButton;
import model.enums.Command;
import model.menus.PauseMenu;
import model.world.World;
import states.PlayingState;
import states.saves.SaveBeforeCloseState;
import states.saves.SaveBeforeMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.TerminalSize;
import model.world.elements.player.PlayerCharacter;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PauseMenuControllerTest {

    private PauseMenuController controller;

    @Mock
    private PauseMenu menuMock;

    @Mock
    private Game gameMock;

    @Mock
    private World worldMock;

    @Mock
    private GUI guiMock;

    @Mock
    private OptionButton buttonMock;

    @Mock
    private Screen screenMock; // <--- NOVO


    @Mock
    private PlayerCharacter playerMock; // --- NOVO: Mock do Jogador ---

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Configuração do GUI (que já tinhas)
        when(gameMock.getGui()).thenReturn(guiMock);
        when(guiMock.getScreen()).thenReturn(screenMock);
        when(screenMock.getTerminalSize()).thenReturn(new TerminalSize(50, 50));

        when(menuMock.getSelectedButton()).thenReturn(buttonMock);

        // --- NOVO: Configurar o World para devolver o Player ---
        when(worldMock.getPlayer()).thenReturn(playerMock);

        // --- NOVO: Configurar o Player para ter vida (caso seja necessário no construtor) ---
        when(playerMock.getHealth()).thenReturn(100);

        controller = new PauseMenuController(menuMock, worldMock);
    }

    @Test
    void testNavigateDown() {
        controller.update(gameMock, Command.DOWN);
        verify(menuMock, times(1)).setSelectedButtonNext();
    }

    @Test
    void testNavigateUp() {
        controller.update(gameMock, Command.UP);
        verify(menuMock, times(1)).setSelectedButtonPrevious();
    }

    @Test
    void testGoBack() {
        // A tecla BACK deve voltar ao estado anterior (o jogo)
        controller.update(gameMock, Command.BACK);
        verify(gameMock, times(1)).goToPreviousState();
    }

    @Test
    void testSelectResume() {
        // Simular botão "RESUME"
        when(buttonMock.getName()).thenReturn("RESUME");

        controller.update(gameMock, Command.SELECT);

        // Deve voltar para o PlayingState
        verify(gameMock).setState(any(PlayingState.class));
    }

    @Test
    void testSelectTitleMenu() {
        // Simular botão "TITLE MENU"
        when(buttonMock.getName()).thenReturn("TITLE MENU");

        controller.update(gameMock, Command.SELECT);

        // Deve ir para o estado de "Guardar antes de ir ao Menu"
        verify(gameMock).setState(any(SaveBeforeMenuState.class));
    }

    @Test
    void testSelectExitButton() {
        // Simular botão "EXIT" (Nota: no teu código há "EXIT" e "SAVE AND EXIT")
        when(buttonMock.getName()).thenReturn("EXIT");

        controller.update(gameMock, Command.SELECT);

        // Deve ir para o estado de "Guardar antes de Fechar"
        verify(gameMock).setState(any(SaveBeforeCloseState.class));
    }

    @Test
    void testForceCloseGame() {
        // Se clicar no X da janela ou Alt+F4
        controller.update(gameMock, Command.CLOSE_GAME);

        // Deve ir para o estado de "Guardar antes de Fechar"
        verify(gameMock).setState(any(SaveBeforeCloseState.class));
    }

    @Test
    void testSelectSaveAndExit() {
        /* * NOTA: Testar "SAVE AND EXIT" é complexo porque o teu código faz:
         * "new SavesParser().writeSave(save)"
         * Isto tenta escrever um ficheiro real no disco.
         * * O teste abaixo garante apenas que o controlador pede o Save ao jogo,
         * o que indica que entrou no bloco if correto.
         */

        when(buttonMock.getName()).thenReturn("SAVE AND EXIT");

        try {
            controller.update(gameMock, Command.SELECT);
        } catch (RuntimeException e) {
            // Ignoramos erros de IO/Parsing pois não queremos testar a escrita de ficheiros aqui
        }

        // Verificamos se ele tentou ir buscar o Save para o guardar
        verify(gameMock).getSave();
    }
}