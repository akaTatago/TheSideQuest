package states;

import model.Command;
import model.GUI;
import model.Game;
import model.Model;
import viewer.Viewer;

import java.io.IOException;

public abstract class State<T> {
    private Model model;
    private Viewer<T> viewer;

    public State(Model model) {
        this.model = model;
        this.viewer = getViewer();
    }

    public Model getModel() {
        return model;
    }

    public abstract Viewer<T> getViewer();

    public void update(Game game, GUI gui) throws IOException {
        Command command = gui.getNextCommand();
        model.update(game, command);
        viewer.draw(gui);
    }
}
