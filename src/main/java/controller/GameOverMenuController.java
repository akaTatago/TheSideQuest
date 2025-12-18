package controller;

import model.Game;
import model.enums.Command;
import model.menus.GameOverMenu;
import model.menus.TitleMenu;
import model.menus.saves.LoadSave;
import model.menus.saves.SelectSave;
import states.TitleMenuState;
import states.saves.LoadSaveState;
import states.saves.SelectSaveState;

public class GameOverMenuController extends Controller<GameOverMenu> {
    public GameOverMenuController(GameOverMenu model) {
        super(model);
    }

    public void update(Game game, Command command) {
        if(command == Command.DOWN){
            getModel().setSelectedButtonNext();
        }
        else if(command == Command.UP){
            getModel().setSelectedButtonPrevious();
        }

        if(command == Command.CLOSE_GAME || command == Command.FORCE_CLOSE_GAME) {
            game.setState(null);
        }


        if (command == Command.SELECT) {
            int windowWidth = game.getGui().getColumns();
            int windowHeight = game.getGui().getRows();

            if (getModel().getSelectedButton().getName().equals("LOAD SAVE")) {
                game.setState(new LoadSaveState(new LoadSave()));
            }

            if (getModel().getSelectedButton().getName().equals("TITLE MENU")) {
                game.setState(new TitleMenuState(new TitleMenu()));
            }

            if (getModel().getSelectedButton().getName().equals("EXIT")) {
                game.setState(null);
            }
        }
    }
}
