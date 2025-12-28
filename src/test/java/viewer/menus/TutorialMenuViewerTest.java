package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.menus.OptionButton;
import model.menus.TutorialMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class TutorialMenuViewerTest {
    private TutorialMenuViewer viewer;
    private TutorialMenu mockMenu;
    private GUI mockGui;
    private TextGraphics mockTg;

    @BeforeEach
    void setUp() {
        mockMenu = mock(TutorialMenu.class);
        mockGui = mock(GUI.class);
        Screen mockScreen = mock(Screen.class);
        mockTg = mock(TextGraphics.class);


        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        when(mockMenu.getTitle()).thenReturn(List.of("TUTORIAL"));
        when(mockMenu.getInstructions()).thenReturn(Arrays.asList(
                "How to Play",
                "Use arrows to move"
        ));


        OptionButton mockExit = mock(OptionButton.class);
        when(mockExit.getName()).thenReturn("BACK");
        when(mockMenu.getOptions()).thenReturn(List.of(mockExit));

        viewer = new TutorialMenuViewer(mockMenu);
    }

    @Test
    void testDrawElements_TutorialContent() {

        viewer.drawElements(mockGui);


        verify(mockTg).setForegroundColor(TextColor.ANSI.CYAN);
        verify(mockTg).putString(anyInt(), anyInt(), eq("TUTORIAL"));


        verify(mockTg, times(2)).enableModifiers(SGR.BOLD);


        verify(mockTg).setForegroundColor(TextColor.ANSI.GREEN);
        verify(mockTg).putString(anyInt(), anyInt(), eq("How to Play"));


        verify(mockTg).setForegroundColor(TextColor.ANSI.WHITE);
        verify(mockTg).putString(anyInt(), anyInt(), eq("Use arrows to move"));

        verify(mockTg).setForegroundColor(TextColor.ANSI.RED);
        verify(mockTg).putString(anyInt(), anyInt(), contains("> BACK <"));


        verify(mockTg, atLeast(2)).disableModifiers(SGR.BOLD);
    }
}