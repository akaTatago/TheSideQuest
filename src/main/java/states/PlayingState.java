package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.WorldController;
import model.enums.Command;
import model.world.World;
import viewer.Viewer;
import viewer.world.WorldViewer;

public class PlayingState extends State<World>{
    public PlayingState(World world) {
        super(world);
    }

    @Override
    public Viewer<World> getViewer() {
        return new WorldViewer(getModel());
    }

    @Override
    public Controller<World> getController() {
        return new WorldController(getModel());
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
            if (c == 'w') return Command.UP;
            if (c == 's') return Command.DOWN;
            if (c == 'a') return Command.LEFT;
            if (c == 'd') return Command.RIGHT;
        }

        return super.getCommand(key);
    }
}