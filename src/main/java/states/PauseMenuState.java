package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.PauseMenuController;
import model.GUI;
import model.Game;
import model.Save;
import model.menus.PauseMenu;
import model.enums.Command;
import model.world.World;
import viewer.menus.PauseMenuViewer;
import viewer.Viewer;

import java.io.IOException;

public class PauseMenuState extends State<PauseMenu> {
    private final World world;
    private Save save;

    public PauseMenuState(World world, Save save) {
        super(new PauseMenu());
        this.world = world;
        this.save = save;
    }

    @Override
    public Controller<PauseMenu> getController() {
        return new PauseMenuController(getModel(), world, save);
    }

    @Override
    public Viewer<PauseMenu> getViewer() {
        return new PauseMenuViewer(getModel());
    }

    @Override
    public void update(Game game, GUI gui) throws IOException {
        gui.clear();

        KeyStroke key = gui.getNextAction();
        Command command = getCommand(key);

        getController().update(game, command);

        getViewer().draw(gui);

        gui.refresh();
    }

    @Override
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