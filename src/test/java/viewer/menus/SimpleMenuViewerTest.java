package viewer.menus;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.menus.Menu;
import model.menus.OptionButton;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class SimpleMenuViewerTest {
    private SimpleMenuViewer<Menu> viewer;
    private Menu mockMenu;
    private GUI mockGui;
    private TextGraphics mockTg;

    @BeforeEach
    void setUp() {
        mockMenu = mock(Menu.class);
        mockGui = mock(GUI.class);
        Screen mockScreen = mock(Screen.class);
        mockTg = mock(TextGraphics.class);

        // 1. Configurar GUI e Screen para dimensões
        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        // 2. Configurar o Título (Importante para o .getFirst())
        when(mockMenu.getTitle()).thenReturn(List.of("MAIN MENU"));

        // 3. Configurar Botões
        OptionButton button1 = mock(OptionButton.class);
        OptionButton button2 = mock(OptionButton.class);

        when(button1.getName()).thenReturn("START");
        when(button1.isSelectable()).thenReturn(true);
        when(button1.getColor()).thenReturn(TextColor.ANSI.WHITE);

        when(button2.getName()).thenReturn("LOCKED");
        when(button2.isSelectable()).thenReturn(false); // Testar o cinzento (BLACK_BRIGHT)

        when(mockMenu.getOptions()).thenReturn(Arrays.asList(button1, button2));
        when(mockMenu.getSelectedButton()).thenReturn(button1);

        viewer = new SimpleMenuViewer<>(mockMenu);
    }

    @Test
    void testDrawElements_TitleAndButtons() {
        // Act
        viewer.drawElements(mockGui);

        // Assert: Título centrado
        verify(mockTg).putString(anyInt(), anyInt(), eq("MAIN MENU"));

        // Assert: Botão selecionado com decoração
        verify(mockTg).setForegroundColor(TextColor.ANSI.RED);
        verify(mockTg).putString(anyInt(), anyInt(), contains("> START <"));

        // Assert: Botão não selecionável deve estar em cinzento
        verify(mockTg).setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
        verify(mockTg).putString(anyInt(), anyInt(), eq("LOCKED"));
    }
}