package viewer.hud;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.InfoBar;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class InfoBarViewerTest {
    private InfoBarViewer viewer;
    private InfoBar mockInfoBar;
    private GUI mockGui;
    private Screen mockScreen;
    private TextGraphics mockTg;

    @BeforeEach
    void setUp() {
        mockInfoBar = mock(InfoBar.class);
        mockGui = mock(GUI.class);
        mockScreen = mock(Screen.class);
        mockTg = mock(TextGraphics.class);

        // Configurar a cadeia de chamadas: gui.getScreen().newTextGraphics()
        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);

        // Configurar dados fictícios no modelo
        when(mockInfoBar.getHealth()).thenReturn(100);
        when(mockInfoBar.getQuest()).thenReturn("Find the Key");

        viewer = new InfoBarViewer(mockInfoBar, 20, 80, 2);
    }

    @Test
    void testDrawElements_Logic() {
        // Act
        viewer.drawElements(mockGui);

        // Assert - Verifica se o fundo preto foi desenhado
        verify(mockTg).setBackgroundColor(TextColor.ANSI.BLACK);
        verify(mockTg).fillRectangle(any(TerminalPosition.class), any(TerminalSize.class), eq(' '));

        // Assert - Verifica se o texto da HUD contém a informação do modelo
        verify(mockTg).setForegroundColor(TextColor.ANSI.WHITE);
        verify(mockTg).putString(eq(1), eq(20), contains("Health: 100"));
        verify(mockTg).putString(eq(1), eq(20), contains("Quest: Find the Key"));
    }
}