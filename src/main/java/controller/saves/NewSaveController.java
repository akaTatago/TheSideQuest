package controller.saves;

import controller.Controller;
import model.Game;
import model.saves.Save;
import model.enums.Command;
import model.menus.saves.NewSave;
import model.world.World;
import states.PlayingState;

public class NewSaveController extends Controller<NewSave> {
    public NewSaveController(NewSave newSave) {
        super(newSave);
    }
    // fixme esc to go back
    // fixme actual saving
    // fixme controllers IDK ANYMORE

    @Override
    public void update(Game game, Command command) {

        if (command == Command.BACKSPACE) {
            getModel().removeLastChar();
        }

        if (command == Command.SELECT) {
            if (getModel().isValid()) {
                String saveName = getModel().getName();
                Save save = new Save(saveName);

                int windowWidth = game.getGui().getColumns();
                int windowHeight = game.getGui().getRows();

                game.setSave(save);
                game.setState(new PlayingState(new World(3, 3, windowWidth, windowHeight, save), game.getGui()));
            }
        }

        if(command == Command.CLOSE_GAME || command == Command.FORCE_CLOSE_GAME) {
            game.setState(null);
        }
    }

    public void onCharTyped(char c) {
        if (Character.isLetterOrDigit(c) || c == '_' || c == '-') {
            getModel().addChar(c);
        }
    }
}