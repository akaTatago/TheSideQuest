//import com.googlecode.lanterna.TerminalSize;
//import com.googlecode.lanterna.graphics.TextGraphics;
//import com.googlecode.lanterna.input.KeyStroke;
//import com.googlecode.lanterna.input.KeyType;
//import com.googlecode.lanterna.screen.Screen;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.io.IOException;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//public class MenuScreenTest {
//
//    private Screen screen;
//    private MenuScreen menu;
//    private TextGraphics tg;
//
//    @BeforeEach
//    void setup() throws IOException {
//        screen = mock(Screen.class);
//        tg = mock(TextGraphics.class);
//        menu = new MenuScreen();
//
//        // IMPORTANTE: usar doReturn(...) porque estes métodos lançam IOException;
//        // doReturn não invoca o método real no mock, evita checked exceptions.
//        doReturn(tg).when(screen).newTextGraphics();
//        doReturn(new TerminalSize(120, 40)).when(screen).getTerminalSize();
//        doReturn(null).when(screen).doResizeIfNecessary();
//    }
//
//    @Test
//    void testDownArrowSelectsExit() throws IOException {
//        // simula: primeiro ArrowDown, depois Enter
//        doReturn(new KeyStroke(KeyType.ArrowDown), new KeyStroke(KeyType.Enter))
//                .when(screen).pollInput();
//
//        MenuScreen.Option result = menu.show(screen);
//        assertEquals(MenuScreen.Option.EXIT, result);
//    }
//
//    @Test
//    void testUpArrowStaysStart() throws IOException {
//        doReturn(new KeyStroke(KeyType.ArrowUp), new KeyStroke(KeyType.Enter))
//                .when(screen).pollInput();
//
//        MenuScreen.Option result = menu.show(screen);
//        assertEquals(MenuScreen.Option.START, result);
//    }
//
//    @Test
//    void testUpThenDownSelectsExit() throws IOException {
//        doReturn(
//                new KeyStroke(KeyType.ArrowDown),
//                new KeyStroke(KeyType.ArrowUp),
//                new KeyStroke(KeyType.ArrowDown),
//                new KeyStroke(KeyType.Enter)
//        ).when(screen).pollInput();
//
//        MenuScreen.Option result = menu.show(screen);
//        assertEquals(MenuScreen.Option.EXIT, result);
//    }
//
//    @Test
//    void testEnterSelectsStartByDefault() throws IOException {
//        doReturn(new KeyStroke(KeyType.Enter)).when(screen).pollInput();
//
//        MenuScreen.Option result = menu.show(screen);
//        assertEquals(MenuScreen.Option.START, result);
//    }
//
//    @Test
//    void testEscapeReturnsExit() throws IOException {
//        doReturn(new KeyStroke(KeyType.Escape)).when(screen).pollInput();
//
//        MenuScreen.Option result = menu.show(screen);
//        assertEquals(MenuScreen.Option.EXIT, result);
//    }
//
//    @Test
//    void testDrawMenuIsCalled() throws IOException {
//        // Simula ↓ e depois Enter
//        doReturn(new KeyStroke(KeyType.ArrowDown), new KeyStroke(KeyType.Enter))
//                .when(screen).pollInput();
//
//        menu.show(screen);
//
//        // Verifica que o código pediu TextGraphics e refresh
//        verify(screen, atLeastOnce()).newTextGraphics();
//        verify(screen, atLeastOnce()).refresh();
//    }
//}
