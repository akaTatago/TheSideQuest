package model;

import model.world.elements.item.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.AbstractMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryTest {

    private Inventory inventory;

    @Mock
    private Item itemMock1;

    @Mock
    private Item itemMock2;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
    }

    @Test
    void testInitialState() {
        assertTrue(inventory.isEmpty());
        assertEquals(0, inventory.getItemAmount(itemMock1));
    }

    @Test
    void testAddItem() {
        // 1. Adicionar item novo
        inventory.addItem(itemMock1, 5);

        assertTrue(inventory.hasItem(itemMock1));
        assertEquals(5, inventory.getItemAmount(itemMock1));

        // 2. Adicionar mais quantidade ao mesmo item (Stacking)
        inventory.addItem(itemMock1, 3);
        assertEquals(8, inventory.getItemAmount(itemMock1));
    }

    @Test
    void testAddItemNegativeAmount() {
        // Tentar adicionar valor negativo deve lançar exceção
        Exception exception = assertThrows(RuntimeException.class, () -> {
            inventory.addItem(itemMock1, -1);
        });

        assertEquals("Inventory ERR. amount needs to be positive", exception.getMessage());
    }

    @Test
    void testRemoveItemPartial() {
        // Arrange
        inventory.addItem(itemMock1, 10);

        // Act
        inventory.removeItem(itemMock1, 4);

        // Assert
        assertEquals(6, inventory.getItemAmount(itemMock1));
        assertTrue(inventory.hasItem(itemMock1));
    }

    @Test
    void testRemoveItemFull() {
        // Arrange
        inventory.addItem(itemMock1, 5);

        // Act - Remover tudo o que existe
        inventory.removeItem(itemMock1, 5);

        // Assert
        assertFalse(inventory.hasItem(itemMock1)); // Deve ter sido removido do HashMap
        assertEquals(0, inventory.getItemAmount(itemMock1));
    }

    @Test
    void testRemoveItemExceptions() {
        // Caso 1: Remover quantidade negativa
        assertThrows(RuntimeException.class, () ->
                        inventory.removeItem(itemMock1, -5),
                "Devia falhar com amount negativo"
        );

        // Caso 2: Remover item que não existe no inventário
        assertThrows(RuntimeException.class, () ->
                        inventory.removeItem(itemMock1, 1),
                "Devia falhar porque o item não existe"
        );

        // Caso 3: Remover mais do que existe
        inventory.addItem(itemMock1, 5);
        assertThrows(RuntimeException.class, () ->
                        inventory.removeItem(itemMock1, 6),
                "Devia falhar porque tentamos remover 6 de 5"
        );
    }

    @Test
    void testClearInventory() {
        inventory.addItem(itemMock1, 5);
        inventory.addItem(itemMock2, 3);

        assertFalse(inventory.isEmpty());

        inventory.clearInventory();

        assertTrue(inventory.isEmpty());
        assertEquals(0, inventory.getItemAmount(itemMock1));
    }

    @Test
    void testSetRawInventorySuccess() {
        // Arrange
        Inventory otherInventory = new Inventory();
        otherInventory.addItem(itemMock1, 10);

        // O nosso inventário ESTÁ vazio, o outro NÃO ESTÁ vazio
        // Esta é a única condição onde o setRawInventory funciona

        // Act
        inventory.setRawInventory(otherInventory);

        // Assert
        assertEquals(10, inventory.getItemAmount(itemMock1));
    }

    @Test
    void testSetRawInventoryFailConditions() {
        Inventory otherInventory = new Inventory();
        otherInventory.addItem(itemMock1, 10);

        // Caso 1: O nosso inventário JÁ tem coisas (não deve substituir)
        inventory.addItem(itemMock2, 5);
        inventory.setRawInventory(otherInventory);

        // Deve manter o item2 (5) e ignorar o item1 (10)
        assertTrue(inventory.hasItem(itemMock2));
        assertFalse(inventory.hasItem(itemMock1));

        // Limpar para o próximo teste
        inventory.clearInventory();

        // Caso 2: O inventário de origem está vazio (não deve fazer nada)
        Inventory emptyInventory = new Inventory();
        inventory.setRawInventory(emptyInventory);
        assertTrue(inventory.isEmpty());
    }

    @Test
    void testEnumerateItems() {
        // Arrange
        // Precisamos de simular o comportamento de getName() do Item
        when(itemMock1.getName()).thenReturn("Espada");
        when(itemMock2.getName()).thenReturn("Poção");

        inventory.addItem(itemMock1, 1);
        inventory.addItem(itemMock2, 5);

        // Act
        List<AbstractMap.SimpleEntry<String, Integer>> list = inventory.enumerateItems();

        // Assert
        assertEquals(2, list.size());

        // Verificamos se a lista contém os elementos certos
        // Nota: Como é um HashMap, a ordem não é garantida, por isso procuramos na lista
        boolean foundEspada = list.stream().anyMatch(e -> e.getKey().equals("Espada") && e.getValue() == 1);
        boolean foundPocao = list.stream().anyMatch(e -> e.getKey().equals("Poção") && e.getValue() == 5);

        assertTrue(foundEspada, "Devia conter Espada com quantidade 1");
        assertTrue(foundPocao, "Devia conter Poção com quantidade 5");
    }
}