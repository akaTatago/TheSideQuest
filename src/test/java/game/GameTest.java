package game;

import model.saves.Save;
import states.State;
import states.menus.TitleMenuState; // Importante para validar o estado inicial
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GameTest {

    @Mock
    private GUI guiMock;
    @Mock
    private State stateMock1;
    @Mock
    private State stateMock2;
    @Mock
    private Save saveMock;

    private Game game;

    @BeforeEach
    void setUp() {
        // O construtor inicia sempre com TitleMenuState
        game = new Game(guiMock);
    }

    @Test
    void testConstructorInitialState() {
        // Verifica se o jogo começa com o TitleMenuState
        assertNotNull(game.getState());
        assertTrue(game.getState() instanceof TitleMenuState);
        assertEquals(guiMock, game.getGui());
    }

    @Test
    void testSetState() {
        // O estado inicial é TitleMenuState. Vamos mudar para stateMock1
        game.setState(stateMock1);

        assertEquals(stateMock1, game.getState());
    }

    @Test
    void testGoToPreviousState() {
        // Estado inicial = TitleMenuState
        State initialState = game.getState();

        // Mudamos para Estado 1
        game.setState(stateMock1);
        assertEquals(stateMock1, game.getState());

        // Mudamos para Estado 2
        game.setState(stateMock2);
        assertEquals(stateMock2, game.getState());

        // Voltar atrás -> deve ir para Estado 1
        game.goToPreviousState();
        assertEquals(stateMock1, game.getState());

        // Voltar atrás de novo -> deve ir para TitleMenuState (inicial)
        game.goToPreviousState();
        assertEquals(initialState, game.getState());
    }

    @Test
    void testGoToPreviousStateWithEmptyHistory() {
        // Se tentarmos voltar atrás logo no início (sem histórico), não deve dar erro
        State initialState = game.getState();

        game.goToPreviousState();

        // Deve manter-se no mesmo estado
        assertEquals(initialState, game.getState());
    }

    @Test
    void testClearAndSetState() {
        // Enchemos o histórico
        game.setState(stateMock1);
        game.setState(stateMock2);

        // Limpamos tudo e definimos um novo estado
        game.clearAndSetState(stateMock1);

        assertEquals(stateMock1, game.getState());

        // Se tentarmos voltar atrás, não deve haver nada (ou seja, fica no stateMock1)
        // porque o histórico foi apagado.
        game.goToPreviousState();
        assertEquals(stateMock1, game.getState());
    }

    @Test
    void testSaveManagement() {
        assertFalse(game.hasSave());
        assertNull(game.getSave());

        game.setSave(saveMock);

        assertTrue(game.hasSave());
        assertEquals(saveMock, game.getSave());

        game.clearSave();

        assertFalse(game.hasSave());
        assertNull(game.getSave());
    }

    @Test
    void testRunLoop() throws IOException {
        /* Este teste é "tricky". O método run() tem um loop while(state != null).
           Se não tivermos cuidado, o teste entra em loop infinito.

           Estratégia:
           1. Definimos o estado atual como stateMock1.
           2. Quando o jogo chamar stateMock1.update(), nós forçamos o jogo a definir o estado como null.
           3. Isso vai quebrar o loop while na próxima verificação.
        */

        // Configurar o comportamento do Mock
        doAnswer(invocation -> {
            Game gameArg = invocation.getArgument(0);
            gameArg.setState(null); // Isto faz o loop parar
            return null;
        }).when(stateMock1).update(eq(game), eq(guiMock));

        // Injetar o mock
        game.setState(stateMock1);

        // Executar o loop
        game.run();

        // Verificações
        verify(stateMock1, times(1)).update(eq(game), eq(guiMock)); // O update correu uma vez
        verify(guiMock, times(1)).close(); // O GUI fechou no fim
    }
}