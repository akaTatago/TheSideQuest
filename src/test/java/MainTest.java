import game.GUI;
import game.Game;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

public class MainTest {

    @Test
    void testGameInitialization() {
        GUI mockGui = mock(GUI.class);
        Game game = new Game(mockGui);

        // Verificar se o estado inicial não é nulo
        assertNotNull(game.getState());
    }
}
