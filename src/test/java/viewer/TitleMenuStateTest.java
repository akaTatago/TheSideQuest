package viewer;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.GUI;
import model.menus.TitleMenu;
import model.enums.Command;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import viewer.menus.TitleMenuViewer;

import java.io.IOException;

import static org.mockito.Mockito.*;

class TitleMenuViewerTest {
    private TitleMenu menu;
    private GUI gui;
    private Screen screen;
    private TextGraphics textGraphics;
    private TerminalSize terminalSize;

    @BeforeEach
    void setup() {
        menu = new TitleMenu();

        gui = mock(GUI.class);
        screen = mock(Screen.class);
        textGraphics = mock(TextGraphics.class);

        terminalSize = new TerminalSize(120, 40);

        when(gui.getScreen()).thenReturn(screen);
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        when(screen.getTerminalSize()).thenReturn(terminalSize);
    }

    @Test
    void testDraw() throws IOException {
        TitleMenuViewer viewer = new TitleMenuViewer(menu);

        viewer.draw(gui);

        verify(textGraphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
        verify(textGraphics, atLeastOnce()).setForegroundColor(any(TextColor.class));
    }

    @Test
    void testSelectedOptionUsesSelectedColor() throws IOException {
        TitleMenuViewer viewer = new TitleMenuViewer(menu);

        viewer.draw(gui);

        verify(textGraphics, atLeastOnce()).setForegroundColor(TextColor.ANSI.GREEN);
    }

    @Test
    void testNonSelectedOptionUsesNormalColor() throws IOException {
        menu.update(null, Command.DOWN);

        TitleMenuViewer viewer = new TitleMenuViewer(menu);

        viewer.draw(gui);

        verify(textGraphics, atLeastOnce()).setForegroundColor(TextColor.ANSI.WHITE);
    }
}
