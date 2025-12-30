package model;

import model.world.elements.item.Item;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class InventoryTest {

    private Inventory inventory;
    private Item mockItem;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        mockItem = Mockito.mock(Item.class);

        when(mockItem.getName()).thenReturn("Sword");
    }

    @Test
    void testAddItem_NewItem() {

        inventory.addItem(mockItem, 5);


        assertTrue(inventory.hasItem(mockItem), "Inventory must contain the item");
        assertEquals(5, inventory.getItemAmount(mockItem), "The amount must be 5");
    }

    @Test
    void testAddItem_ExistingItem_SumsAmount() {

        inventory.addItem(mockItem, 5);


        inventory.addItem(mockItem, 3);

        assertEquals(8, inventory.getItemAmount(mockItem), "5 + 3 must be 8");
    }

    @Test
    void testAddItem_NegativeAmount_ThrowsException() {

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            inventory.addItem(mockItem, -1);
        });

        assertEquals("Inventory ERR. amount needs to be positive", exception.getMessage());
    }

    @Test
    void testRemoveItem_PartialAmount() {

        inventory.addItem(mockItem, 10);


        inventory.removeItem(mockItem, 4);


        assertEquals(6, inventory.getItemAmount(mockItem), "10 - 4 must be 6");
        assertTrue(inventory.hasItem(mockItem), "The Item must still exist");
    }

    @Test
    void testRemoveItem_FullAmount_RemovesKey() {

        inventory.addItem(mockItem, 5);


        inventory.removeItem(mockItem, 5);

        assertFalse(inventory.hasItem(mockItem), "The item must be removed if its amount becomes 0");
        assertEquals(0, inventory.getItemAmount(mockItem));
    }

    @Test
    void testRemoveItem_Exceptions() {

        assertThrows(RuntimeException.class, () -> inventory.removeItem(mockItem, -5));


        assertThrows(RuntimeException.class, () -> inventory.removeItem(mockItem, 1));


        inventory.addItem(mockItem, 5);
        assertThrows(RuntimeException.class, () -> inventory.removeItem(mockItem, 10));
    }

    @Test
    void testClearInventory() {

        inventory.addItem(mockItem, 10);
        assertFalse(inventory.isEmpty());

        inventory.clearInventory();


        assertTrue(inventory.isEmpty());
        assertFalse(inventory.hasItem(mockItem));
    }

    @Test
    void testEnumerateItems() {

        Item item2 = Mockito.mock(Item.class);
        when(item2.getName()).thenReturn("Potion");

        inventory.addItem(mockItem, 2);
        inventory.addItem(item2, 5);


        List<AbstractMap.SimpleEntry<String, Integer>> list = inventory.enumerateItems();

        assertEquals(2, list.size());

        boolean hasSword = list.stream().anyMatch(e -> e.getKey().equals("Sword") && e.getValue() == 2);
        boolean hasPotion = list.stream().anyMatch(e -> e.getKey().equals("Potion") && e.getValue() == 5);

        assertTrue(hasSword, "Item Sword must have an amount of 2");
        assertTrue(hasPotion, "Item Potion must have an amount of 5");
    }

    @Test
    void testSetRawInventory_Logic() {

        Inventory newInventory = new Inventory();
        newInventory.addItem(mockItem, 99);


        inventory.setRawInventory(newInventory);

        assertEquals(99, inventory.getItemAmount(mockItem), "The Inventory must have been replaced");
    }

    @Test
    void testSetRawInventory_IgnoredIfCurrentNotEmpty() {

        inventory.addItem(mockItem, 1);
        Inventory newInventory = new Inventory();
        Item item2 = Mockito.mock(Item.class);
        newInventory.addItem(item2, 99);


        inventory.setRawInventory(newInventory);

        assertEquals(1, inventory.getItemAmount(mockItem));
        assertFalse(inventory.hasItem(item2));
    }

    @Test
    void shouldThrowWhenAmountIsNotPositive() {
        RuntimeException ex = Assertions.assertThrows(
                RuntimeException.class,
                () -> inventory.addItem(mockItem, -1)
        );

        Assertions.assertEquals(
                "Inventory ERR. amount needs to be positive",
                ex.getMessage()
        );

        RuntimeException ex2 = Assertions.assertThrows(
                RuntimeException.class,
                () -> inventory.removeItem(mockItem, -1)
        );

        Assertions.assertEquals(
                "Inventory ERR. amount needs to be positive",
                ex2.getMessage()
        );
    }

}