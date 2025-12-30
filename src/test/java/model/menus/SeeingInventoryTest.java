package model.menus;

import com.googlecode.lanterna.TextColor;
import model.Inventory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class SeeingInventoryTest {

    @Mock
    private Inventory inventoryMock;

    @Test
    void testEmptyInventory() {

        when(inventoryMock.isEmpty()).thenReturn(true);

        SeeingInventory menu = new SeeingInventory(inventoryMock);

        List<OptionButton> options = menu.getOptions();

        assertEquals(2, options.size());

        assertEquals("GO BACK", options.get(0).getName());
        assertEquals("Nothing to see here...", options.get(1).getName());
    }

    @Test
    void testPopulatedInventorySorting() {

        when(inventoryMock.isEmpty()).thenReturn(false);


        List<AbstractMap.SimpleEntry<String, Integer>> mockItems = new ArrayList<>();
        mockItems.add(new AbstractMap.SimpleEntry<>("Zelda Sword", 1));
        mockItems.add(new AbstractMap.SimpleEntry<>("Apple", 10));
        mockItems.add(new AbstractMap.SimpleEntry<>("Mana Potion", 5));

        when(inventoryMock.enumerateItems()).thenReturn(mockItems);


        SeeingInventory menu = new SeeingInventory(inventoryMock);

        List<OptionButton> options = menu.getOptions();


        assertEquals(4, options.size());


        assertEquals("GO BACK", options.get(0).getName());


        assertEquals("Apple->10", options.get(1).getName());


        assertEquals("Mana Potion->5", options.get(2).getName());


        assertEquals("Zelda Sword->1", options.get(3).getName());
    }

    @Test
    void testGoBackIsInitiallySelected() {
        when(inventoryMock.isEmpty()).thenReturn(true);

        SeeingInventory menu = new SeeingInventory(inventoryMock);

        OptionButton selected = menu.getSelectedButton();

        assertEquals("GO BACK", selected.getName());
    }

    @Test
    void testButtonColors() {

        when(inventoryMock.isEmpty()).thenReturn(false);
        List<AbstractMap.SimpleEntry<String, Integer>> mockItems = new ArrayList<>();
        mockItems.add(new AbstractMap.SimpleEntry<>("Item", 1));
        when(inventoryMock.enumerateItems()).thenReturn(mockItems);

        SeeingInventory menu = new SeeingInventory(inventoryMock);


        OptionButton goBack = menu.getOptions().get(0);
        assertEquals(TextColor.ANSI.GREEN, goBack.getColor());
        assertEquals(TextColor.ANSI.RED, goBack.getSelectedColor());


        OptionButton itemBtn = menu.getOptions().get(1);
        assertEquals(TextColor.ANSI.WHITE, itemBtn.getColor());
        assertEquals(TextColor.ANSI.WHITE_BRIGHT, itemBtn.getSelectedColor());
    }

    @Test
    void testInitialSelection() {
        when(inventoryMock.isEmpty()).thenReturn(true);
        SeeingInventory menu = new SeeingInventory(inventoryMock);


        assertEquals(0, menu.getSelectedButtonIndex());
    }
}