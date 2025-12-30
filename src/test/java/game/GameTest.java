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

        game = new Game(guiMock);
    }

    @Test
    void testConstructorInitialState() {

        assertNotNull(game.getState());
        assertInstanceOf(TitleMenuState.class, game.getState());
        assertEquals(guiMock, game.getGui());
    }

    @Test
    void testSetState() {

        game.setState(stateMock1);

        assertEquals(stateMock1, game.getState());
    }

    @Test
    void testGoToPreviousState() {

        State initialState = game.getState();


        game.setState(stateMock1);
        assertEquals(stateMock1, game.getState());


        game.setState(stateMock2);
        assertEquals(stateMock2, game.getState());


        game.goToPreviousState();
        assertEquals(stateMock1, game.getState());


        game.goToPreviousState();
        assertEquals(initialState, game.getState());
    }

    @Test
    void testGoToPreviousStateWithEmptyHistory() {

        State initialState = game.getState();

        game.goToPreviousState();


        assertEquals(initialState, game.getState());
    }

    @Test
    void testClearAndSetState() {

        game.setState(stateMock1);
        game.setState(stateMock2);


        game.clearAndSetState(stateMock1);

        assertEquals(stateMock1, game.getState());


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

        doAnswer(invocation -> {
            Game gameArg = invocation.getArgument(0);
            gameArg.setState(null);
            return null;
        }).when(stateMock1).update(eq(game), eq(guiMock));


        game.setState(stateMock1);


        game.run();


        verify(stateMock1, times(1)).update(eq(game), eq(guiMock));
        verify(guiMock, times(1)).close(); // Verify that the GUI closes in the end
    }
}