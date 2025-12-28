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

        // 1. Configurar GUI e Screen (Necessário para width/height)
        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        // 2. Configurar o Título (Lista de Strings)
        List<String> titleList = Arrays.asList("GAME OVER");
        when(mockMenu.getTitle()).thenReturn(titleList);

        // 3. Configurar os Botões
        when(mockMenu.getOptions()).thenReturn(Arrays.asList(mockButton));
        when(mockMenu.getSelectedButton()).thenReturn(mockButton); // Botão selecionado

        // 4. Configurar propriedades do Botão (Evitar NullPointer nas cores e nomes)
        when(mockButton.getName()).thenReturn("Restart");
        when(mockButton.getColor()).thenReturn(TextColor.ANSI.WHITE);
        when(mockButton.getSelectedColor()).thenReturn(TextColor.ANSI.YELLOW);

        viewer = new GameOverMenuViewer(mockMenu);
    }

    @Test
    void testDrawElements_BasicFlow() {
        // Act
        viewer.drawElements(mockGui);

        // Assert: Verifica se o fundo preto foi desenhado
        verify(mockTg).setBackgroundColor(TextColor.ANSI.BLACK);

        // Assert: Verifica se o título foi escrito (pelo menos uma vez)
        verify(mockTg).putString(anyInt(), anyInt(), eq("GAME OVER"));

        // Assert: Verifica se o botão selecionado foi desenhado com a decoração "> <"
        verify(mockTg).putString(anyInt(), anyInt(), contains("> Restart <"));
    }
}