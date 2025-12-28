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
        // O construtor não recebe parâmetros, cria o modelo internamente
        gameOverState = new GameOverState();
    }

    @Test
    void testInitialization() {
        // Verifica se o modelo foi criado automaticamente
        Assertions.assertNotNull(gameOverState.getModel());
        Assertions.assertTrue(gameOverState.getModel() instanceof GameOverMenu);

        // Verifica se Viewer e Controller são os corretos
        Assertions.assertTrue(gameOverState.getController() instanceof GameOverMenuController);
        Assertions.assertNotNull(gameOverState.getViewer());
    }

    @Test
    void testGetCommand_Navigation() {
        // Setas
        Assertions.assertEquals(Command.UP, gameOverState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.DOWN, gameOverState.getCommand(new KeyStroke(KeyType.ArrowDown)));

        // WASD (W e S)
        Assertions.assertEquals(Command.UP, gameOverState.getCommand(new KeyStroke('w', false, false)));
        Assertions.assertEquals(Command.DOWN, gameOverState.getCommand(new KeyStroke('s', false, false)));
    }

    @Test
    void testGetCommand_Selection() {
        // Enter e 'z'
        Assertions.assertEquals(Command.SELECT, gameOverState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, gameOverState.getCommand(new KeyStroke('z', false, false)));
    }

    @Test
    void testGetCommand_Inheritance() {
        // Verifica se ainda herda comandos da classe State (como 'q' para fechar)
        Assertions.assertEquals(Command.CLOSE_GAME, gameOverState.getCommand(new KeyStroke('q', false, false)));
    }
}