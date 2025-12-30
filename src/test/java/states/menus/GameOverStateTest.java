package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.menus.GameOverMenuController;
import model.enums.Command;
import model.menus.GameOverMenu;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import viewer.Viewer;

class GameOverStateTest {

    private GameOverState gameOverState;

    @BeforeEach
    void setUp() {

        gameOverState = new GameOverState();
    }

    @Test
    void testInitialization() {

        Assertions.assertNotNull(gameOverState.getModel());
        Assertions.assertInstanceOf(GameOverMenu.class, gameOverState.getModel());


        Assertions.assertInstanceOf(GameOverMenuController.class, gameOverState.getController());
        Assertions.assertNotNull(gameOverState.getViewer());
    }

    @Test
    void testGetCommand_Navigation() {

        Assertions.assertEquals(Command.UP, gameOverState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, gameOverState.getCommand(new KeyStroke(KeyType.ArrowDown)));


        Assertions.assertEquals(Command.UP, gameOverState.getCommand(new KeyStroke('w', false, false)));
        Assertions.assertEquals(Command.DOWN, gameOverState.getCommand(new KeyStroke('s', false, false)));
    }

    @Test
    void testGetCommand_Selection() {

        Assertions.assertEquals(Command.SELECT, gameOverState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, gameOverState.getCommand(new KeyStroke('z', false, false)));
    }

    @Test
    void testGetCommand_Inheritance() {

        Assertions.assertEquals(Command.CLOSE_GAME, gameOverState.getCommand(new KeyStroke('q', false, false)));
    }
}