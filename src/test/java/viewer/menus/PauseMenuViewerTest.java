package viewer.menus;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.menus.OptionButton;
import model.menus.PauseMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;

import static org.mockito.Mockito.*;

class PauseMenuViewerTest {
    private PauseMenuViewer viewer;
    private PauseMenu mockMenu;
    private GUI mockGui;
    private TextGraphics mockTg;
    private OptionButton mockButton;

    @BeforeEach
    void setUp() {
        mockMenu = mock(PauseMenu.class);
        mockGui = mock(GUI.class);
        Screen mockScreen = mock(Screen.class);
        mockTg = mock(TextGraphics.class);
        mockButton = mock(OptionButton.class);

        // 1. Configuração da GUI e Screen
        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        // 2. Configuração do Título (Evita IndexOutOfBounds no get(0))
        when(mockMenu.getTitle()).thenReturn(Arrays.asList("PAUSED"));

        // 3. Configuração dos Botões e Seleção
        when(mockMenu.getOptions()).thenReturn(Arrays.asList(mockButton));
        when(mockMenu.getSelectedButton()).thenReturn(mockButton);

        // 4. Configuração do Botão (Evita NullPointerException)
        when(mockButton.getName()).thenReturn("Resume");
        when(mockButton.getColor()).thenReturn(TextColor.ANSI.WHITE);
        when(mockButton.getSelectedColor()).thenReturn(TextColor.ANSI.YELLOW);

        viewer = new PauseMenuViewer(mockMenu);
    }

    @Test
    void testDrawElements_CorrectCentering() {
        // Act
        viewer.drawElements(mockGui);

        // Assert: Verifica se o título foi escrito no 1/3 da altura (height/3 = 8)
        verify(mockTg).putString(anyInt(), eq(8), eq("PAUSED"));

        // Assert: Verifica se o botão selecionado tem os decoradores "> <"
        verify(mockTg).putString(anyInt(), anyInt(), contains("> Resume <"));
    }
}