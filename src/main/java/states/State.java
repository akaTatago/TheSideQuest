package states;

import controller.Controller;
import model.Command;
import model.GUI;
import model.Game;
import viewer.Viewer;

import java.io.IOException;

public abstract class State<T> {
    private T model;
    private Controller<T> controller;
    private Viewer<T> viewer;

    public State(T model) {
        this.model = model;
        this.viewer = getViewer();
        this.controller = getController();
    }

    public T getModel() {
        return model;
    }

    public abstract Controller<T> getController();
    public abstract Viewer<T> getViewer();

    public void update(Game game, GUI gui) throws IOException {
        Command command = gui.getNextCommand();
        controller.update(game, command);
        viewer.draw(gui);
    }
}
