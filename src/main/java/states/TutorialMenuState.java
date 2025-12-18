package states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.TutorialMenuController;
import model.menus.TutorialMenu;
import model.enums.Command;
import viewer.Viewer;
import viewer.menus.TutorialMenuViewer;

public class TutorialMenuState extends State<TutorialMenu> {

    public TutorialMenuState(TutorialMenu model) {
        super(model);
    }

    @Override
    public Viewer<TutorialMenu> getViewer() {
        return new TutorialMenuViewer(getModel());
    }

    @Override
    public Controller<TutorialMenu> getController() {
        return new TutorialMenuController(getModel());
    }

    @Override
    public Command getCommand(KeyStroke key) {
        if (key == null) return Command.NONE;

        if (key.getKeyType() == KeyType.Enter) return Command.SELECT;
        if (key.getKeyType() == KeyType.Escape) return Command.BACK;

        if (key.getKeyType() == KeyType.Character) {
            if (Character.toLowerCase(key.getCharacter()) == 'z') return Command.SELECT;
        }

        return Command.NONE;
    }
}
