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

        // 1. Configurar GUI e Dimensões
        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        // 2. Configurar Título Multi-linha (Testa o loop do título)
        List<String> asciiTitle = Arrays.asList("LINE 1", "LINE 2");
        when(mockMenu.getTitle()).thenReturn(asciiTitle);

        // 3. Configurar Botões
        OptionButton startButton = mock(OptionButton.class);
        when(startButton.getName()).thenReturn("START");
        when(startButton.getColor()).thenReturn(TextColor.ANSI.WHITE);

        when(mockMenu.getOptions()).thenReturn(Arrays.asList(startButton));
        when(mockMenu.getSelectedButton()).thenReturn(startButton);

        viewer = new TitleMenuViewer(mockMenu);
    }

    @Test
    void testDrawElements_TitleRendering() {
        // Act
        viewer.drawElements(mockGui);

        // Assert: Verifica se ambas as linhas do título foram desenhadas em VERDE
        verify(mockTg).setForegroundColor(TextColor.ANSI.GREEN);
        verify(mockTg).putString(anyInt(), anyInt(), eq("LINE 1"));
        verify(mockTg).putString(anyInt(), anyInt(), eq("LINE 2"));

        // Assert: Verifica se o botão selecionado aparece com decoração em VERMELHO
        verify(mockTg).setForegroundColor(TextColor.ANSI.RED);
        verify(mockTg).putString(anyInt(), anyInt(), contains("> START <"));
    }
}