package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.menus.SeeingInventoryController;
import model.Inventory;
import model.enums.Command;
import model.world.World;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.mock;

class SeeingInventoryStateTest {

    private SeeingInventoryState inventoryState;
    private World mockWorld;
    private Inventory mockInventory;

    @BeforeEach
    void setUp() {
        mockWorld = mock(World.class);
        mockInventory = mock(Inventory.class);

        // Criamos o state passando os mocks necessários
        inventoryState = new SeeingInventoryState(mockWorld, mockInventory);
    }

    @Test
    void testInitialization() {
        // Verifica se o modelo SeeingInventory foi criado corretamente
        Assertions.assertNotNull(inventoryState.getModel());

        // Verifica se o controller e viewer são os esperados
        Assertions.assertTrue(inventoryState.getController() instanceof SeeingInventoryController);
        Assertions.assertNotNull(inventoryState.getViewer());
    }

    @Test
    void testGetCommand_Navigation() {
        // Setas e WASD (W/S)
        Assertions.assertEquals(Command.UP, inventoryState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, inventoryState.getCommand(new KeyStroke('s', false, false)));
    }

    @Test
    void testGetCommand_Selection() {
        // Enter e 'z'
        Assertions.assertEquals(Command.SELECT, inventoryState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, inventoryState.getCommand(new KeyStroke('z', false, false)));
    }

    @Test
    void testGetCommand_ToggleInventory() {
        // Testar as teclas de atalho que fecham o inventário
        Assertions.assertEquals(Command.BACK, inventoryState.getCommand(new KeyStroke('i', false, false)));
        Assertions.assertEquals(Command.BACK, inventoryState.getCommand(new KeyStroke('v', false, false)));

        // Verifica se ignora o Case
        Assertions.assertEquals(Command.BACK, inventoryState.getCommand(new KeyStroke('I', false, false)));
    }

    @Test
    void testGetCommand_Inheritance() {
        // O Escape deve continuar a funcionar através da classe State base
        Assertions.assertEquals(Command.BACK, inventoryState.getCommand(new KeyStroke(KeyType.Escape)));
    }
}