package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.menus.PauseMenuController;
import model.enums.Command;
import model.world.World;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PauseMenuStateTest {

    private PauseMenuState pauseMenuState;
    private World mockWorld;

    @BeforeEach
    void setUp() {
        mockWorld = Mockito.mock(World.class);
        pauseMenuState = new PauseMenuState(mockWorld);
    }

    @Test
    void testInitializationAndDependencies() {

        Assertions.assertNotNull(pauseMenuState.getModel(), "O PauseMenu não deve ser nulo");

        Controller<?> controller = pauseMenuState.getController();
        Assertions.assertTrue(controller instanceof PauseMenuController);
    }

    @Test
    void testGetCommand_Navigation() {

        Assertions.assertEquals(Command.UP, pauseMenuState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, pauseMenuState.getCommand(new KeyStroke(KeyType.ArrowDown)));


        Assertions.assertEquals(Command.UP, pauseMenuState.getCommand(new KeyStroke('w', false, false)));
        Assertions.assertEquals(Command.DOWN, pauseMenuState.getCommand(new KeyStroke('s', false, false)));
    }

    @Test
    void testGetCommand_Selection() {

        Assertions.assertEquals(Command.SELECT, pauseMenuState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, pauseMenuState.getCommand(new KeyStroke('z', false, false)));
    }

    @Test
    void testGetCommand_Inheritance() {

        Assertions.assertEquals(Command.BACK, pauseMenuState.getCommand(new KeyStroke(KeyType.Escape)));
    }
}