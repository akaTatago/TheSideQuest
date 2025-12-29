package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.menus.QuestsLogController;
import game.GUI;
import game.Game;
import model.enums.Command;
import model.menus.QuestsLog;
import model.quests.Quest;
import model.world.World;
import states.State;
import viewer.Viewer;
import viewer.menus.QuestsLogViewer;

import java.io.IOException;
import java.util.List;

public class QuestsLogState extends State<QuestsLog> {
    private final World world;

    public QuestsLogState(World world, Quest currentQuest, List<Quest> completedQuests) {
        super(new QuestsLog(currentQuest, completedQuests));
        this.world = world;
    }

    public Controller<QuestsLog> getController() {
        return new QuestsLogController(getModel(), world);
    }

    @Override
    public Viewer<QuestsLog> getViewer() {return new QuestsLogViewer(getModel());}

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
            if (c == 'b' || c == 'j') return Command.BACK;
        }
        return super.getCommand(key);
    }
}
