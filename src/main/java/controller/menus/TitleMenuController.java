package controller.menus;

import controller.Controller;
import model.enums.Command;
import game.Game;
import model.menus.TutorialMenu;
import model.menus.saves.SelectSave;
import model.menus.TitleMenu;
import states.menus.TutorialMenuState;
import states.saves.SelectSaveState;

public class TitleMenuController extends Controller<TitleMenu> {
    public TitleMenuController(TitleMenu model) {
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

             if (getModel().getSelectedButton().getName().equals("START")) {
                 game.setState(new SelectSaveState(new SelectSave()));
             }

             if (getModel().getSelectedButton().getName().equals("EXIT")) {
                 game.setState(null);
             }

            if (getModel().getSelectedButton().getName().equals("TUTORIAL")) {
                game.setState(new TutorialMenuState(new TutorialMenu()));
            }
        }
    }
}