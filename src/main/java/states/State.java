package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import model.enums.Command;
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
        gui.clear();

        KeyStroke key = gui.getNextAction();
        Command command = getCommand(key);
        controller.update(game, command);
        viewer.draw(gui);

        gui.refresh();
    }


    protected Command getCommand(KeyStroke key) {
        if (key == null) return Command.NONE;

        if (key.getKeyType() == KeyType.EOF) return Command.FORCE_CLOSE_GAME;
        if (key.getKeyType() == KeyType.Escape) return Command.BACK;
        if (key.getKeyType() == KeyType.Character) {
            if (key.getCharacter() == 'q') return Command.CLOSE_GAME;
            if (key.getCharacter() == 'c') return Command.BACK;
        }

        return Command.NONE;
    }
}
