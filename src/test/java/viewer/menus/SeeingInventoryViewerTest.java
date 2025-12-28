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


        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockScreen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        when(mockInventory.getTitle()).thenReturn(List.of("INVENTORY"));


        OptionButton itemButton = mock(OptionButton.class);
        when(itemButton.getName()).thenReturn("Health Potion -> 10");
        when(itemButton.getColor()).thenReturn(TextColor.ANSI.WHITE);
        when(itemButton.getSelectedColor()).thenReturn(TextColor.ANSI.YELLOW);

        OptionButton backButton = mock(OptionButton.class);
        when(backButton.getName()).thenReturn("Back");
        when(backButton.getColor()).thenReturn(TextColor.ANSI.WHITE);
        when(backButton.getSelectedColor()).thenReturn(TextColor.ANSI.RED);

        when(mockInventory.getSelectedButton()).thenReturn(itemButton);

        viewer = new SeeingInventoryViewer(mockInventory);
    }

    @Test
    void testDrawElements_InventoryFlow() {

        viewer.drawElements(mockGui);


        verify(mockTg).putString(anyInt(), anyInt(), eq("INVENTORY"));

        verify(mockTg).putString(anyInt(), anyInt(), contains("Health Potion"));
        verify(mockTg).putString(anyInt(), anyInt(), contains("10"));

        verify(mockTg).putString(anyInt(), anyInt(), contains("Back"));
    }
}