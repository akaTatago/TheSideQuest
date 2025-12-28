package viewer.menus;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.menus.GameOverMenu;
import model.menus.OptionButton;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class GameOverMenuViewerTest {
    private GameOverMenuViewer viewer;
    private GameOverMenu mockMenu;
    private GUI mockGui;
    private TextGraphics mockTg;
    private OptionButton mockButton;

    @BeforeEach
    void setUp() {
        mockMenu = mock(GameOverMenu.class);
        mockGui = mock(GUI.class);
        Screen mockScreen = mock(Screen.class);
        mockTg = mock(TextGraphics.class);
        mockButton = mock(OptionButton.class);


        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));


        List<String> titleList = Arrays.asList("GAME OVER");
        when(mockMenu.getTitle()).thenReturn(titleList);


        when(mockMenu.getOptions()).thenReturn(Arrays.asList(mockButton));
        when(mockMenu.getSelectedButton()).thenReturn(mockButton);


        when(mockButton.getName()).thenReturn("Restart");
        when(mockButton.getColor()).thenReturn(TextColor.ANSI.WHITE);
        when(mockButton.getSelectedColor()).thenReturn(TextColor.ANSI.YELLOW);

        viewer = new GameOverMenuViewer(mockMenu);
    }

    @Test
    void testDrawElements_BasicFlow() {

        viewer.drawElements(mockGui);


        verify(mockTg).setBackgroundColor(TextColor.ANSI.BLACK);


        verify(mockTg).putString(anyInt(), anyInt(), eq("GAME OVER"));


        verify(mockTg).putString(anyInt(), anyInt(), contains("> Restart <"));
    }
}