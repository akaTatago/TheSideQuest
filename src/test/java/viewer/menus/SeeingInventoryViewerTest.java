package viewer.menus;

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
    private SeeingInventoryViewer viewer;
    private SeeingInventory mockInventory;
    private GUI mockGui;
    private TextGraphics mockTg;

    @BeforeEach
    void setUp() {
        mockInventory = mock(SeeingInventory.class);
        mockGui = mock(GUI.class);
        Screen mockScreen = mock(Screen.class);
        mockTg = mock(TextGraphics.class);

        // 1. Configuração da GUI e Dimensões
        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        // 2. Configuração do Título
        when(mockInventory.getTitle()).thenReturn(List.of("INVENTORY"));

        // 3. Configuração dos Botões (Itens do Inventário)
        OptionButton itemButton = mock(OptionButton.class);
        when(itemButton.getName()).thenReturn("Health Potion -> 10");
        when(itemButton.getColor()).thenReturn(TextColor.ANSI.WHITE);
        when(itemButton.getSelectedColor()).thenReturn(TextColor.ANSI.YELLOW);

        OptionButton backButton = mock(OptionButton.class);
        when(backButton.getName()).thenReturn("Back");
        when(backButton.getColor()).thenReturn(TextColor.ANSI.WHITE);
        when(backButton.getSelectedColor()).thenReturn(TextColor.ANSI.RED);

        when(mockInventory.getOptions()).thenReturn(Arrays.asList(itemButton, backButton));

        // Simular que o primeiro item está selecionado
        when(mockInventory.getSelectedButton()).thenReturn(itemButton);

        viewer = new SeeingInventoryViewer(mockInventory);
    }

    @Test
    void testDrawElements_InventoryFlow() {
        // Act
        viewer.drawElements(mockGui);

        // Assert: Verifica o título
        verify(mockTg).putString(anyInt(), anyInt(), eq("INVENTORY"));

        // Assert: Verifica se formatou a linha do item corretamente (Potion e 10)
        // O String.format cria uma linha com espaços, verificamos se contém os dados
        verify(mockTg).putString(anyInt(), anyInt(), contains("Health Potion"));
        verify(mockTg).putString(anyInt(), anyInt(), contains("10"));

        // Assert: Verifica se o botão "Back" (sem ->) foi desenhado centralizado
        verify(mockTg).putString(anyInt(), anyInt(), contains("Back"));
    }
}