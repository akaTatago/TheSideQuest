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
        // Arrange
        when(inventoryMock.isEmpty()).thenReturn(true);

        // Act
        SeeingInventory menu = new SeeingInventory(inventoryMock);

        // Assert
        List<OptionButton> options = menu.getOptions();

        // Deve ter 2 opções: "GO BACK" e "Nothing to see here..."
        assertEquals(2, options.size());

        assertEquals("GO BACK", options.get(0).getName());
        assertEquals("Nothing to see here...", options.get(1).getName());
    }

    @Test
    void testPopulatedInventorySorting() {
        // Arrange
        when(inventoryMock.isEmpty()).thenReturn(false);

        // Criamos uma lista DESORDENADA para garantir que o menu a ordena
        List<AbstractMap.SimpleEntry<String, Integer>> mockItems = new ArrayList<>();
        mockItems.add(new AbstractMap.SimpleEntry<>("Zelda Sword", 1));
        mockItems.add(new AbstractMap.SimpleEntry<>("Apple", 10));
        mockItems.add(new AbstractMap.SimpleEntry<>("Mana Potion", 5));

        when(inventoryMock.enumerateItems()).thenReturn(mockItems);

        // Act
        SeeingInventory menu = new SeeingInventory(inventoryMock);

        // Assert
        List<OptionButton> options = menu.getOptions();

        // Tamanho: 1 (GO BACK) + 3 (Items) = 4
        assertEquals(4, options.size());

        // Índice 0: Sempre GO BACK
        assertEquals("GO BACK", options.get(0).getName());

        // Índice 1: Apple (A vem primeiro)
        assertEquals("Apple->10", options.get(1).getName());

        // Índice 2: Mana Potion (M vem a seguir)
        assertEquals("Mana Potion->5", options.get(2).getName());

        // Índice 3: Zelda Sword (Z é o último)
        assertEquals("Zelda Sword->1", options.get(3).getName());
    }

    @Test
    void testButtonColors() {
        // Arrange
        when(inventoryMock.isEmpty()).thenReturn(false);
        List<AbstractMap.SimpleEntry<String, Integer>> mockItems = new ArrayList<>();
        mockItems.add(new AbstractMap.SimpleEntry<>("Item", 1));
        when(inventoryMock.enumerateItems()).thenReturn(mockItems);

        // Act
        SeeingInventory menu = new SeeingInventory(inventoryMock);

        // Assert
        // Botão GO BACK (Verde/Vermelho)
        OptionButton goBack = menu.getOptions().get(0);
        assertEquals(TextColor.ANSI.GREEN, goBack.getColor());
        assertEquals(TextColor.ANSI.RED, goBack.getSelectedColor());

        // Botão do Item (Branco/Branco Brilhante)
        OptionButton itemBtn = menu.getOptions().get(1);
        assertEquals(TextColor.ANSI.WHITE, itemBtn.getColor());
        assertEquals(TextColor.ANSI.WHITE_BRIGHT, itemBtn.getSelectedColor());
    }

    @Test
    void testInitialSelection() {
        when(inventoryMock.isEmpty()).thenReturn(true);
        SeeingInventory menu = new SeeingInventory(inventoryMock);

        // Deve começar selecionado no "GO BACK" (índice 0)
        assertEquals(0, menu.getSelectedButtonIndex());
    }
}