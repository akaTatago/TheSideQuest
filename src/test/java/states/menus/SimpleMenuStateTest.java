package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import model.enums.Command;
import model.menus.Menu;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class SimpleMenuStateTest {

    private static class MenuStateStub extends SimpleMenuState<Menu> {
        public MenuStateStub(Menu model) { super(model); }
        @Override
        public Controller<Menu> getController() { return null; }
    }

    private MenuStateStub menuState;
    private Menu mockMenu;

    @BeforeEach
    void setUp() {
        mockMenu = Mockito.mock(Menu.class);
        menuState = new MenuStateStub(mockMenu);
    }

    @Test
    void testGetCommand_Navigation() {

        Assertions.assertEquals(Command.UP, menuState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, menuState.getCommand(new KeyStroke(KeyType.ArrowDown)));


        Assertions.assertEquals(Command.UP, menuState.getCommand(new KeyStroke('w', false, false)));
        Assertions.assertEquals(Command.DOWN, menuState.getCommand(new KeyStroke('S', false, false)));
    }

    @Test
    void testGetCommand_Selection() {

        Assertions.assertEquals(Command.SELECT, menuState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, menuState.getCommand(new KeyStroke('z', false, false)));
    }

    @Test
    void testGetViewer_Type() {

        Assertions.assertNotNull(menuState.getViewer());
    }
}