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
        // Defines the 'default' terminal size, in order to align the items centrally
        when(screenMock.getTerminalSize()).thenReturn(new TerminalSize(120, 40));

        viewer = new SeeingInventoryViewer(menuMock);
    }

    @Test
    void testDrawTitle() {
        when(menuMock.getTitle()).thenReturn(List.of("INVENTORY"));
        when(menuMock.getOptions()).thenReturn(Arrays.asList());

        viewer.drawElements(guiMock);

        verify(tgMock).setForegroundColor(TextColor.ANSI.YELLOW);
        verify(tgMock).enableModifiers(SGR.BOLD);
        verify(tgMock).putString(55, 13, "INVENTORY");
    }

    @Test
    void testDrawInventoryItems() {
        when(menuMock.getTitle()).thenReturn(List.of("INVENTORY"));

        OptionButton item1 = mock(OptionButton.class);
        when(item1.getName()).thenReturn("Health Potion -> 5");
        when(item1.getColor()).thenReturn(TextColor.ANSI.WHITE);

        OptionButton item2 = mock(OptionButton.class);
        when(item2.getName()).thenReturn("Sword -> 1");
        when(item2.getColor()).thenReturn(TextColor.ANSI.WHITE);

        when(menuMock.getOptions()).thenReturn(Arrays.asList(item1, item2));
        when(menuMock.getSelectedButton()).thenReturn(item1); // First item selected
        when(item1.getSelectedColor()).thenReturn(TextColor.ANSI.CYAN);

        viewer.drawElements(guiMock);

        // Check the line formatting
        // "Health Potion                5"
        String expectedLine1 = String.format("%-28s %4s", "Health Potion", "5");

        verify(tgMock).setForegroundColor(TextColor.ANSI.CYAN);
        verify(tgMock).putString(anyInt(), anyInt(), eq(expectedLine1));

        // Check the second Item (not selected)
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

        verify(tgMock).putString(anyInt(), anyInt(), eq("Nothing"));
    }
}