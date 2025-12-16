package states.saves;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.Controller;
import controller.saves.NewSaveController;
import model.enums.Command;
import model.menus.saves.NewSave;
import states.State;
import viewer.Viewer;
import viewer.menus.NewSaveViewer;

public class NewSaveState extends State<NewSave> {

    public NewSaveState(NewSave model) {
        super(model);
    }

    @Override
    public Viewer<NewSave> getViewer() {
        return new NewSaveViewer(getModel());
    }

    @Override
    public Controller<NewSave> getController() {
        return new NewSaveController(getModel());
    }

    @Override
    protected Command getCommand(KeyStroke key) {
        if (key == null) return Command.NONE;

        if (key.getKeyType() == KeyType.EOF) return Command.FORCE_CLOSE_GAME;
        if (key.getKeyType() == KeyType.Enter) return Command.SELECT;
        if (key.getKeyType() == KeyType.Backspace) return Command.BACKSPACE;
        if (key.getKeyType() == KeyType.Escape) return Command.CLOSE_GAME;

        if (key.getKeyType() == KeyType.Character) {
            ((NewSaveController) getController())
                    .onCharTyped(key.getCharacter());
        }

        return Command.NONE;
    }
}
