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

        // 1. Configurar GUI e Dimensões
        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        // 2. Configurar Título e Instruções
        when(mockMenu.getTitle()).thenReturn(List.of("TUTORIAL"));
        when(mockMenu.getInstructions()).thenReturn(Arrays.asList(
                "How to Play",
                "Use arrows to move"
        ));

        // 3. Configurar Botão de Saída (getOptions().get(0))
        OptionButton mockExit = mock(OptionButton.class);
        when(mockExit.getName()).thenReturn("BACK");
        when(mockMenu.getOptions()).thenReturn(List.of(mockExit));

        viewer = new TutorialMenuViewer(mockMenu);
    }

    @Test
    void testDrawElements_TutorialContent() {
        // Act
        viewer.drawElements(mockGui);

        // Assert: Título em Ciano
        verify(mockTg).setForegroundColor(TextColor.ANSI.CYAN);
        verify(mockTg).putString(anyInt(), anyInt(), eq("TUTORIAL"));

        // CORREÇÃO AQUI: Usar times(2) ou atLeastOnce()
        // Como o código chama enableModifiers(SGR.BOLD) duas vezes, o teste falhava.
        verify(mockTg, times(2)).enableModifiers(SGR.BOLD);

        // Assert: Cabeçalho das instruções em Verde
        verify(mockTg).setForegroundColor(TextColor.ANSI.GREEN);
        verify(mockTg).putString(anyInt(), anyInt(), eq("How to Play"));

        // Assert: Texto normal em Branco
        verify(mockTg).setForegroundColor(TextColor.ANSI.WHITE);
        verify(mockTg).putString(anyInt(), anyInt(), eq("Use arrows to move"));

        // Assert: Botão decorado em Vermelho
        verify(mockTg).setForegroundColor(TextColor.ANSI.RED);
        verify(mockTg).putString(anyInt(), anyInt(), contains("> BACK <"));

        // Verificar se os modificadores foram desativados (disableModifiers)
        // O código chama disableModifiers pelo menos duas vezes também.
        verify(mockTg, atLeast(2)).disableModifiers(SGR.BOLD);
    }
}