package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.menus.OptionButton;
import model.menus.TitleMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class TitleMenuViewerTest {
    private TitleMenuViewer viewer;
    private TitleMenu mockMenu;
    private GUI mockGui;
    private TextGraphics mockTg;

    @BeforeEach
    void setUp() {
        mockMenu = mock(TitleMenu.class);
        mockGui = mock(GUI.class);
        Screen mockScreen = mock(Screen.class);
        mockTg = mock(TextGraphics.class);


        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));


        List<String> asciiTitle = Arrays.asList("LINE 1", "LINE 2");
        when(mockMenu.getTitle()).thenReturn(asciiTitle);


        OptionButton startButton = mock(OptionButton.class);
        when(startButton.getName()).thenReturn("START");
        when(startButton.getColor()).thenReturn(TextColor.ANSI.WHITE);

        when(mockMenu.getOptions()).thenReturn(Arrays.asList(startButton));
        when(mockMenu.getSelectedButton()).thenReturn(startButton);

        viewer = new TitleMenuViewer(mockMenu);
    }

    @Test
    void testDrawElements_TitleRendering() {

        viewer.drawElements(mockGui);


        verify(mockTg).setForegroundColor(TextColor.ANSI.GREEN);
        verify(mockTg).putString(anyInt(), anyInt(), eq("LINE 1"));
        verify(mockTg).putString(anyInt(), anyInt(), eq("LINE 2"));


        verify(mockTg).setForegroundColor(TextColor.ANSI.RED);
        verify(mockTg).putString(anyInt(), anyInt(), contains("> START <"));
    }
}