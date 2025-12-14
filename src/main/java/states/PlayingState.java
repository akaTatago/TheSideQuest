package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.WorldController;
import model.GUI;
import model.Game;
import model.InfoBar;
import model.enums.Command;
import model.world.World;
import viewer.InfoBarViewer;
import viewer.Viewer;
import viewer.world.WorldViewer;

import java.io.IOException;

public class PlayingState extends State<World> {
    private final WorldController worldController;
    private final WorldViewer worldViewer;

    private final InfoBar infoBar;
    private final InfoBarViewer infoViewer;

    public PlayingState(World world, GUI gui) {
        super(world);

        this.worldController = new WorldController(world);
        this.worldViewer = new WorldViewer(world);


        this.infoBar = new InfoBar(67, "GO TALK TO THE NPC ");

        this.infoViewer = new InfoBarViewer(40, gui.getWidth(), 8);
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

        // Atualiza o mundo
        getController().update(game, command);

        // Desenha mundo + InfoBar

        getViewer().draw(gui, infoBar);
        gui.refresh();
    }

    protected Command getCommand(KeyStroke key) {
        if (key == null) return Command.NONE;

        if (key.getKeyType() == KeyType.ArrowUp) return Command.UP;
        if (key.getKeyType() == KeyType.ArrowDown) return Command.DOWN;
        if (key.getKeyType() == KeyType.ArrowLeft) return Command.LEFT;
        if (key.getKeyType() == KeyType.ArrowRight) return Command.RIGHT;

        if (key.getKeyType() == KeyType.Character) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'z') return Command.ATTACK;
            if (c == 'x') return Command.INTERACT;
            if (c == 'w') return Command.UP;
            if (c == 's') return Command.DOWN;
            if (c == 'a') return Command.LEFT;
            if (c == 'd') return Command.RIGHT;

            if (key.isShiftDown()) return Command.INTERACT;
        }



        return super.getCommand(key);
    }
}
