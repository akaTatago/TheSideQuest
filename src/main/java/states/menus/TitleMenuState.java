package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.menus.TitleMenuController;
import model.menus.TitleMenu;
import model.enums.Command;
import states.State;
import viewer.menus.TitleMenuViewer;
import viewer.Viewer;

public class TitleMenuState extends State<TitleMenu> {
    public TitleMenuState(TitleMenu titleMenu) {
        super(titleMenu);
    };

    public Viewer<TitleMenu> getViewer() {
        return new TitleMenuViewer((TitleMenu) getModel());
    }
    public Controller<TitleMenu> getController() {return new TitleMenuController((TitleMenu) getModel());}

    public Command getCommand(KeyStroke key) {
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
