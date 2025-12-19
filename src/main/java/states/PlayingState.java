package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.InfoBarController;
import controller.world.WorldController;
import game.GUI;
import game.Game;
import model.InfoBar;
import model.enums.Command;
import model.world.World;
import viewer.hud.InfoBarViewer;
import viewer.Viewer;
import viewer.world.WorldViewer;

import java.io.IOException;

public class PlayingState extends State<World> {
    private final WorldController worldController;
    private final WorldViewer worldViewer;

    private final InfoBar infoBar;
    private final InfoBarController infoController;
    private final InfoBarViewer infoViewer;

    public PlayingState(World world, GUI gui) {
        super(world);

        this.worldController = new WorldController(world);
        this.worldViewer = new WorldViewer(world);

        this.infoBar = new InfoBar(world.getPlayer().getHealth(), "NO QUESTS");
        this.infoController = new InfoBarController(infoBar, world.getPlayer());
        this.infoViewer = new InfoBarViewer(infoBar, gui.getRows()-8, gui.getColumns(), 8);
    }

    @Override
    public Viewer<World> getViewer() {
        return worldViewer;
    }

    @Override
    public Controller<World> getController() {
        return worldController;
    }

    @Override
    public void update(Game game, GUI gui) throws IOException {
        Command command = getCommand(gui.getNextAction());

        worldController.update(game, command); // FIXME
        infoController.update(game, command);

        gui.clear();

        worldViewer.draw(gui);
        infoViewer.draw(gui);

        gui.refresh();
    }

    protected Command getCommand(KeyStroke key) {
        if (key == null) return Command.NONE;

        if (key.getKeyType() == KeyType.ArrowUp) return Command.UP;
        if (key.getKeyType() == KeyType.ArrowDown) return Command.DOWN;
        if (key.getKeyType() == KeyType.ArrowLeft) return Command.LEFT;
        if (key.getKeyType() == KeyType.ArrowRight) return Command.RIGHT;
        if (key.getKeyType() == KeyType.Escape) return Command.PAUSE;

        if (key.getKeyType() == KeyType.Character) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'z') return Command.ATTACK;
            if (c == 'x') return Command.INTERACT;
            if (c == 'w') return Command.UP;
            if (c == 's') return Command.DOWN;
            if (c == 'a') return Command.LEFT;
            if (c == 'd') return Command.RIGHT;
            if (c == 'c') return Command.PAUSE;
            if (c == 'i') return Command.INVENTORY;
            if (c == 'v') return Command.INVENTORY;
            if (c == 'b') return Command.QUESTS;
            if (c == 'j') return Command.QUESTS;
            if (key.isShiftDown()) return Command.INTERACT;
        }

        return super.getCommand(key);
    }
}
