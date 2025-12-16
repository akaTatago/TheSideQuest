package controller.saves;

import controller.Controller;
import model.Game;
import model.enums.Command;
import model.menus.TitleMenu;
import model.menus.saves.NewSave;
import model.menus.saves.SelectSave;
import model.world.World;
import states.PlayingState;
import states.TitleMenuState;
import states.saves.SelectSaveState;

public class NewSaveController extends Controller<NewSave> {
    public NewSaveController(NewSave newSave) {
        super(newSave);
    }

    @Override
    public void update(Game game, Command command) {

        if (command == Command.BACKSPACE) {
            getModel().removeLastChar();
        }

        if (command == Command.SELECT) {
            if (getModel().isValid()) {
                String saveName = getModel().getName();
                System.out.println("Creating save: " + saveName);

                game.setState(new SelectSaveState(new SelectSave()));
            }
        }

        if (command == Command.CLOSE_GAME) {
            game.setState(new SelectSaveState(new SelectSave()));
        }
    }

    public void onCharTyped(char c) {
        if (Character.isLetterOrDigit(c) || c == '_' || c == '-') {
            getModel().addChar(c);
        }
    }
}