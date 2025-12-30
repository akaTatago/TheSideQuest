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

        inventoryState = new SeeingInventoryState(mockWorld, mockInventory);
    }

    @Test
    void testInitialization() {

        Assertions.assertNotNull(inventoryState.getModel());

        Assertions.assertInstanceOf(SeeingInventoryController.class, inventoryState.getController());
        Assertions.assertNotNull(inventoryState.getViewer());
    }

    @Test
    void testGetCommand_Navigation() {

        Assertions.assertEquals(Command.UP, inventoryState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, inventoryState.getCommand(new KeyStroke('s', false, false)));
    }

    @Test
    void testGetCommand_Selection() {

        Assertions.assertEquals(Command.SELECT, inventoryState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, inventoryState.getCommand(new KeyStroke('z', false, false)));
    }

    @Test
    void testGetCommand_ToggleInventory() {

        Assertions.assertEquals(Command.BACK, inventoryState.getCommand(new KeyStroke('i', false, false)));
        Assertions.assertEquals(Command.BACK, inventoryState.getCommand(new KeyStroke('v', false, false)));


        Assertions.assertEquals(Command.BACK, inventoryState.getCommand(new KeyStroke('I', false, false)));
    }

    @Test
    void testGetCommand_Inheritance() {

        Assertions.assertEquals(Command.BACK, inventoryState.getCommand(new KeyStroke(KeyType.Escape)));
    }
}