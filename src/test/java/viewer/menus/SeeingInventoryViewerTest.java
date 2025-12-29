package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.menus.OptionButton;
import model.menus.SeeingInventory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class SeeingInventoryViewerTest {
    private SeeingInventory menuMock;
    private GUI guiMock;
    private Screen screenMock;
    private TextGraphics tgMock;
    private SeeingInventoryViewer viewer;

    @BeforeEach
    void setUp() {
        menuMock = mock(SeeingInventory.class);
        guiMock = mock(GUI.class);
        screenMock = mock(Screen.class);
        tgMock = mock(TextGraphics.class);

        when(guiMock.getScreen()).thenReturn(screenMock);
        when(screenMock.newTextGraphics()).thenReturn(tgMock);
        // Define um tamanho de terminal padrão para os cálculos de centralização
        when(screenMock.getTerminalSize()).thenReturn(new TerminalSize(120, 40));

        viewer = new SeeingInventoryViewer(menuMock);
    }

    @Test
    void testDrawTitle() {
        when(menuMock.getTitle()).thenReturn(List.of("INVENTORY"));
        when(menuMock.getOptions()).thenReturn(Arrays.asList());

        viewer.drawElements(guiMock);

        // Verifica se o título foi desenhado em Amarelo e Negrito
        verify(tgMock).setForegroundColor(TextColor.ANSI.YELLOW);
        verify(tgMock).enableModifiers(SGR.BOLD);
        // Centralizado: (120 - 9) / 2 = 55. Altura: 40 / 3 = 13.
        verify(tgMock).putString(55, 13, "INVENTORY");
    }

    @Test
    void testDrawInventoryItems() {
        when(menuMock.getTitle()).thenReturn(List.of("INVENTORY"));

        // Criar botões que representam itens: "Nome -> Qtd"
        OptionButton item1 = mock(OptionButton.class);
        when(item1.getName()).thenReturn("Health Potion -> 5");
        when(item1.getColor()).thenReturn(TextColor.ANSI.WHITE);

        OptionButton item2 = mock(OptionButton.class);
        when(item2.getName()).thenReturn("Sword -> 1");
        when(item2.getColor()).thenReturn(TextColor.ANSI.WHITE);

        when(menuMock.getOptions()).thenReturn(Arrays.asList(item1, item2));
        when(menuMock.getSelectedButton()).thenReturn(item1); // Primeiro item selecionado
        when(item1.getSelectedColor()).thenReturn(TextColor.ANSI.CYAN);

        viewer.drawElements(guiMock);

        // Verifica o formato da linha (String.format com larguras 28 e 4)
        // "Health Potion                5"
        String expectedLine1 = String.format("%-28s %4s", "Health Potion", "5");

        verify(tgMock).setForegroundColor(TextColor.ANSI.CYAN);
        verify(tgMock).putString(anyInt(), anyInt(), eq(expectedLine1));

        // Verifica o segundo item (não selecionado)
        String expectedLine2 = String.format("%-28s %4s", "Sword", "1");
        verify(tgMock).setForegroundColor(TextColor.ANSI.WHITE);
        verify(tgMock).putString(anyInt(), anyInt(), eq(expectedLine2));
    }

    @Test
    void testDrawEmptyInventory() {
        when(menuMock.getTitle()).thenReturn(List.of("INVENTORY"));

        OptionButton emptyButton = mock(OptionButton.class);
        when(emptyButton.getName()).thenReturn("Nothing");
        when(emptyButton.getColor()).thenReturn(TextColor.ANSI.WHITE);

        when(menuMock.getOptions()).thenReturn(Arrays.asList(emptyButton));
        when(menuMock.getSelectedButton()).thenReturn(emptyButton);

        viewer.drawElements(guiMock);

        // Quando é "Nothing", o código não deve adicionar as setas "> <"
        verify(tgMock).putString(anyInt(), anyInt(), eq("Nothing"));
    }
}