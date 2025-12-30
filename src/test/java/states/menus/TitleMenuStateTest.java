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

        Assertions.assertInstanceOf(TitleMenuController.class, titleMenuState.getController());
        Assertions.assertNotNull(titleMenuState.getViewer());
    }

    @Test
    void testGetCommand_Navigation() {

        Assertions.assertEquals(Command.UP, titleMenuState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, titleMenuState.getCommand(new KeyStroke(KeyType.ArrowDown)));

        Assertions.assertEquals(Command.UP, titleMenuState.getCommand(new KeyStroke('w', false, false)));
        Assertions.assertEquals(Command.DOWN, titleMenuState.getCommand(new KeyStroke('S', false, false)));
    }

    @Test
    void testGetCommand_Selection() {

        Assertions.assertEquals(Command.SELECT, titleMenuState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, titleMenuState.getCommand(new KeyStroke('z', false, false)));
    }

    @Test
    void testGetCommand_Default() {

        Assertions.assertEquals(Command.NONE, titleMenuState.getCommand(new KeyStroke('k', false, false)));
    }
}