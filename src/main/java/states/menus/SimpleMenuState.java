package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import model.enums.Command;
import model.menus.Menu;
import states.State;
import viewer.Viewer;
import viewer.menus.SimpleMenuViewer;

public abstract class SimpleMenuState<T extends Menu> extends State<T> {
    public SimpleMenuState(T t) {
        super(t);
    }

    @Override
    public Viewer<T> getViewer() {
        return new SimpleMenuViewer<T>(getModel());
    }

    @Override
    public abstract Controller<T> getController();

    protected Command getCommand(KeyStroke key) {
        if (key == null) return Command.NONE;

        if (key.getKeyType() == KeyType.ArrowUp) return Command.UP;
        if (key.getKeyType() == KeyType.ArrowDown) return Command.DOWN;
        if (key.getKeyType() == KeyType.Enter) return Command.SELECT;

        if (key.getKeyType() == KeyType.Character) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'z') return Command.SELECT;
            if (c == 'w') return Command.UP;
            if (c == 's') return Command.DOWN;
        }

        return super.getCommand(key);
    }
}