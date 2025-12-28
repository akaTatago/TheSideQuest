package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.menus.TitleMenuController;
import model.enums.Command;
import model.menus.TitleMenu;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.mock;

class TitleMenuStateTest {

    private TitleMenuState titleMenuState;
    private TitleMenu mockTitleMenu;

    @BeforeEach
    void setUp() {
        mockTitleMenu = mock(TitleMenu.class);
        titleMenuState = new TitleMenuState(mockTitleMenu);
    }

    @Test
    void testGetControllerAndViewer() {
        // Verifica se as instâncias criadas são as corretas para o ecrã de título
        Assertions.assertTrue(titleMenuState.getController() instanceof TitleMenuController);
        Assertions.assertNotNull(titleMenuState.getViewer());
    }

    @Test
    void testGetCommand_Navigation() {
        // Setas
        Assertions.assertEquals(Command.UP, titleMenuState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, titleMenuState.getCommand(new KeyStroke(KeyType.ArrowDown)));

        // Letras (W/S)
        Assertions.assertEquals(Command.UP, titleMenuState.getCommand(new KeyStroke('w', false, false)));
        Assertions.assertEquals(Command.DOWN, titleMenuState.getCommand(new KeyStroke('S', false, false)));
    }

    @Test
    void testGetCommand_Selection() {
        // Enter e 'z'
        Assertions.assertEquals(Command.SELECT, titleMenuState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, titleMenuState.getCommand(new KeyStroke('z', false, false)));
    }

    @Test
    void testGetCommand_Default() {
        // Verifica se teclas não mapeadas retornam o que está na classe pai (provavelmente NONE ou CLOSE)
        Assertions.assertEquals(Command.NONE, titleMenuState.getCommand(new KeyStroke('k', false, false)));
    }
}