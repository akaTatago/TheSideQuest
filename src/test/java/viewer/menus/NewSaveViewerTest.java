package viewer.menus;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.menus.saves.NewSave;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class NewSaveViewerTest {
    private NewSaveViewer viewer;
    private NewSave mockNewSave;
    private GUI mockGui;
    private TextGraphics mockTg;

    @BeforeEach
    void setUp() {
        mockNewSave = mock(NewSave.class);
        mockGui = mock(GUI.class);
        Screen mockScreen = mock(Screen.class);
        mockTg = mock(TextGraphics.class);


        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));


        when(mockNewSave.getName()).thenReturn("Hero1");

        viewer = new NewSaveViewer(mockNewSave);
    }

    @Test
    void testDrawElements_BasicLayout() {

        viewer.drawElements(mockGui);


        verify(mockTg).putString(anyInt(), anyInt(), eq("CREATE NEW SAVE"));


        verify(mockTg).putString(anyInt(), anyInt(), eq("Hero1_"));


        verify(mockTg, atLeastOnce()).setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
        verify(mockTg).putString(anyInt(), anyInt(), contains("ENTER = confirm"));
    }
}