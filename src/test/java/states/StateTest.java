package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import model.enums.Command;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import viewer.Viewer;

class StateTest {

    private State<Object> state;
    private Controller<Object> mockController;
    private Viewer<Object> mockViewer;
    private Object mockModel;

    // Criamos uma classe concreta para testar a funcionalidade da classe abstrata
    private class TestState extends State<Object> {
        public TestState(Object model) { super(model); }
        @Override public Controller<Object> getController() { return mockController; }
        @Override public Viewer<Object> getViewer() { return mockViewer; }
    }

    @BeforeEach
    void setUp() {
        mockModel = new Object();
        mockController = Mockito.mock(Controller.class);
        mockViewer = Mockito.mock(Viewer.class);
        state = new TestState(mockModel);
    }

    @Test
    void testGetCommand_NullKey() {
        Assertions.assertEquals(Command.NONE, state.getCommand(null));
    }

    @Test
    void testGetCommand_EOF() {
        KeyStroke key = new KeyStroke(KeyType.EOF);
        Assertions.assertEquals(Command.FORCE_CLOSE_GAME, state.getCommand(key));
    }

    @Test
    void testGetCommand_Escape() {
        KeyStroke key = new KeyStroke(KeyType.Escape);
        Assertions.assertEquals(Command.BACK, state.getCommand(key));
    }

    @Test
    void testGetCommand_CharacterQ() {
        // Simula pressionar a tecla 'q'
        KeyStroke key = new KeyStroke('q', false, false);
        Assertions.assertEquals(Command.CLOSE_GAME, state.getCommand(key));
    }

    @Test
    void testGetCommand_CharacterC() {
        // Simula pressionar a tecla 'c'
        KeyStroke key = new KeyStroke('c', false, false);
        Assertions.assertEquals(Command.BACK, state.getCommand(key));
    }

    @Test
    void testGetCommand_OtherCharacter() {
        // Qualquer outra tecla deve retornar NONE (os movimentos são tratados nos controllers específicos)
        KeyStroke key = new KeyStroke('x', false, false);
        Assertions.assertEquals(Command.NONE, state.getCommand(key));
    }
}