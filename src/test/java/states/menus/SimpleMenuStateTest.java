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

    // Criamos uma implementação concreta apenas para o teste
    private static class MenuStateStub extends SimpleMenuState<Menu> {
        public MenuStateStub(Menu model) { super(model); }
        @Override
        public Controller<Menu> getController() { return null; } // Não necessário para este teste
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
        // Setas
        Assertions.assertEquals(Command.UP, menuState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, menuState.getCommand(new KeyStroke(KeyType.ArrowDown)));

        // WASD (W/S)
        Assertions.assertEquals(Command.UP, menuState.getCommand(new KeyStroke('w', false, false)));
        Assertions.assertEquals(Command.DOWN, menuState.getCommand(new KeyStroke('S', false, false)));
    }

    @Test
    void testGetCommand_Selection() {
        // Enter e 'z'
        Assertions.assertEquals(Command.SELECT, menuState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, menuState.getCommand(new KeyStroke('z', false, false)));
    }

    @Test
    void testGetViewer_Type() {
        // Verifica se o viewer retornado é do tipo genérico correto
        Assertions.assertNotNull(menuState.getViewer());
    }
}