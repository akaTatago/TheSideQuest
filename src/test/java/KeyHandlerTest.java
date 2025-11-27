import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class KeyHandlerTest {

    private KeyHandler keyHandler;
    private Screen screen;

    @BeforeEach
    void setup() {
        keyHandler = new KeyHandler();
        screen = mock(Screen.class);
    }

    @Test
    void testArrowKeys() throws IOException {
        assertEquals(Command.UP, keyHandler.handleKey(new KeyStroke(KeyType.ArrowUp), screen));
        assertEquals(Command.DOWN, keyHandler.handleKey(new KeyStroke(KeyType.ArrowDown), screen));
        assertEquals(Command.LEFT, keyHandler.handleKey(new KeyStroke(KeyType.ArrowLeft), screen));
        assertEquals(Command.RIGHT, keyHandler.handleKey(new KeyStroke(KeyType.ArrowRight), screen));
    }

    @Test
    void testWASDKeys() throws IOException {
        assertEquals(Command.UP, keyHandler.handleKey(new KeyStroke('w', false, false, false), screen));
        assertEquals(Command.DOWN, keyHandler.handleKey(new KeyStroke('s', false, false, false), screen));
        assertEquals(Command.LEFT, keyHandler.handleKey(new KeyStroke('a', false, false, false), screen));
        assertEquals(Command.RIGHT, keyHandler.handleKey(new KeyStroke('d', false, false, false), screen));
    }

    @Test
    void testEOFKey() throws IOException {
        assertEquals(Command.CLOSE_GAME, keyHandler.handleKey(new KeyStroke(KeyType.EOF), screen));
    }

    @Test
    void testQKeyClosesScreen() throws IOException {
        KeyStroke qKey = new KeyStroke('q', false, false, false);
        Command result = keyHandler.handleKey(qKey, screen);

        verify(screen, times(1)).close(); // garante que screen.close() foi chamado
        assertEquals(Command.NONE, result); // ainda retorna NONE
    }

    @Test
    void testOtherCharacterReturnsNone() throws IOException {
        KeyStroke xKey = new KeyStroke('x', false, false, false);
        assertEquals(Command.NONE, keyHandler.handleKey(xKey, screen));
    }
}
