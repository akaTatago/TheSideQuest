package states;

import model.*;
import model.enums.Command;
import org.junit.jupiter.api.Test;
import viewer.Viewer;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StateTest {
    static class TestModel implements Model {
        Game lastGame;
        Command lastCommand;

        @Override
        public void update(Game game, Command command) {
            this.lastGame = game;
            this.lastCommand = command;
        }
    }

    static class TestState extends State<Object> {
        Viewer<Object> createdViewer;

        TestState(Model model) {
            super(model);
        }

        @Override
        public Viewer<Object> getViewer() {
            createdViewer = mock(Viewer.class);
            return createdViewer;
        }
    }

    @Test
    void testUpdateCallsModelAndViewer() throws IOException {
        GUI gui = mock(GUI.class);
        when(gui.getNextCommand()).thenReturn(Command.UP);

        Game game = mock(Game.class);
        TestModel model = new TestModel();

        TestState state = new TestState(model);

        state.update(game, gui);

        assertEquals(game, model.lastGame);
        assertEquals(Command.UP, model.lastCommand);

        verify(state.createdViewer).draw(gui);
    }

    @Test
    void testGetModelReturnsCorrectModel() {
        TestModel model = new TestModel();
        TestState state = new TestState(model);

        assertEquals(model, state.getModel());
    }
}
