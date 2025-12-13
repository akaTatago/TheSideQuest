package model;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import model.enums.Command;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GUITest {

    private GUI gui;
    private Screen screen;

    @BeforeEach
    void setup() {
        screen = mock(Screen.class);
        gui = new GUI(screen);
    }

    // Test main constructor
    @Test
    void testConstructor() {
        assertDoesNotThrow(() -> {
            GUI realGui = new GUI();
            assertNotNull(realGui.getScreen());

            realGui.close();
        });
    }

    // Test arrow keys
    @Test
    void testArrowUP() throws IOException {
        when(screen.pollInput()).thenReturn(new KeyStroke(KeyType.ArrowUp));
        assertEquals(Command.UP, gui.getNextCommand());
    }

    @Test
    void testArrowDOWN() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke(KeyType.ArrowDown) );
        assertEquals(Command.DOWN, gui.getNextCommand());
    }

    @Test
    void testArrowLEFT() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke(KeyType.ArrowLeft) );
        assertEquals(Command.LEFT, gui.getNextCommand());
    }

    @Test
    void testArrowRIGHT() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke(KeyType.ArrowRight) );
        assertEquals(Command.RIGHT, gui.getNextCommand());
    }
    // end arrow keys tests

    // Test WASD keys
    @Test
    void testWKey() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke('w', false, false) );
        assertEquals(Command.UP, gui.getNextCommand());
    }

    @Test
    void testAKey() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke('a', false, false) );
        assertEquals(Command.LEFT, gui.getNextCommand());
    }

    @Test
    void testSKey() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke('s', false, false) );
        assertEquals(Command.DOWN, gui.getNextCommand());
    }

    @Test
    void testDKey() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke('d', false, false) );
        assertEquals(Command.RIGHT, gui.getNextCommand());
    }
    // end of WASD keys tests

    // Test CLOSE_GAME keys
    @Test
    void testEOFKey() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke(KeyType.EOF) );
        assertEquals(Command.CLOSE_GAME, gui.getNextCommand());
    }

    @Test
    void testQKey() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke('q', false, false, false) );
        assertEquals(Command.CLOSE_GAME, gui.getNextCommand());
    }
    // end of CLOSE_GAME keys tests

    // Test a character with no associated command
    @Test
    void testOtherCharacterReturnsNone() throws IOException {
        when(screen.pollInput()).thenReturn( new KeyStroke('x', false, false, false) );
        assertEquals(Command.NONE, gui.getNextCommand());
    }

    @Test
    void testNullKeyReturnsNone() throws IOException {
        when(screen.pollInput()).thenReturn(null);
        assertEquals(Command.NONE, gui.getNextCommand());
    }
    // end

    // Test screen methods
    @Test
    void testClearCallsScreenClear() {
        gui.clear();
        verify(screen).clear();
    }

    @Test
    void testRefreshCallsScreenRefresh() throws IOException {
        gui.refresh();
        verify(screen).refresh();
    }

    @Test
    void testCloseCallsScreenClose() throws IOException {
        gui.close();
        verify(screen).close();
    }

    @Test
    void testGetScreenReturnsInjectedScreen() {
        assertEquals(screen, gui.getScreen());
    }
    //end
}
