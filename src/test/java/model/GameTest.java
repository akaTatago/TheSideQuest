package model;

import model.enums.Command;
import org.junit.jupiter.api.Test;
import states.State;
import viewer.Viewer;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameTest {
    static class TestModel implements Model {
        boolean updated = false;
        @Override
        public void update(Game game, Command command) {
            updated = true;
            game.setState(null); // terminates game loop
        }
    }

    @Test
    void testRunCallsStateUpdateAndEnds() throws IOException, InterruptedException {
        GUI gui = mock(GUI.class);

        TestModel model = new TestModel();

        Viewer<Object> viewer = mock(Viewer.class);

        State<Object> state = new State<>(model) {
            @Override
            public Viewer<Object> getViewer() {
                return viewer;
            }
        };

        Game game = new Game(gui);
        game.setState(state);

        Thread gameThread = new Thread(game::run);
        gameThread.start();

        gameThread.join(100);
        assertFalse(gameThread.isAlive(), "Game thread should have finished");

        assertTrue(model.updated, "Model.update should be called");
        verify(gui).close();
    }
}
