package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.GameOverMenuController;
import controller.PauseMenuController;
import model.GUI;
import model.Game;
import model.enums.Command;
import model.menus.GameOverMenu;
import viewer.Viewer;
import viewer.menus.GameOverMenuViewer;

import java.io.IOException;

public class GameOverState extends State<GameOverMenu> {

    public GameOverState() {
        super(new GameOverMenu());
    }

    public Controller<GameOverMenu> getController() {
        return new GameOverMenuController(getModel());
    }

    public Viewer<GameOverMenu> getViewer() {
        return new GameOverMenuViewer(getModel());
    }

    public void update(Game game, GUI gui) throws IOException {
        gui.clear();

        KeyStroke key = gui.getNextAction();
        Command command = getCommand(key);

        getController().update(game, command);
        getViewer().draw(gui);

        gui.refresh();
    }

    protected Command getCommand(KeyStroke key) {
        if (key == null) return Command.NONE;

        if (key.getKeyType() == KeyType.ArrowUp) return Command.UP;
        if (key.getKeyType() == KeyType.ArrowDown) return Command.DOWN;
        if (key.getKeyType() == KeyType.Enter) return Command.SELECT;

        if (key.getKeyType() == KeyType.Character) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'w') return Command.UP;
            if (c == 's') return Command.DOWN;
            if (c == 'z') return Command.SELECT;
        }
        return super.getCommand(key);
    }
}
