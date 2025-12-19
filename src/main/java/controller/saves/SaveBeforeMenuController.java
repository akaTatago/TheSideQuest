package controller.saves;

import controller.Controller;
import game.Game;
import model.enums.Command;
import model.menus.TitleMenu;
import model.menus.saves.SaveBeforeMenu;
import model.saves.Save;
import model.saves.SavesParser;
import states.menus.TitleMenuState;

import java.io.IOException;

public class SaveBeforeMenuController extends Controller<SaveBeforeMenu> {
    public SaveBeforeMenuController(SaveBeforeMenu saveBeforeMenu) {
        super(saveBeforeMenu);
    }

    public void update(Game game, Command command) {
        if(command == Command.DOWN){
            getModel().setSelectedButtonNext();
        }
        else if(command == Command.UP){
            getModel().setSelectedButtonPrevious();
        }

        if(command == Command.CLOSE_GAME || command == Command.BACK) {
            game.goToPreviousState();
        }

        if (command == Command.SELECT) {
            if (!getModel().getSelectedButton().isSelectable()) return;

            if (getModel().getSelectedButton().getName().contains("NO")) { // go back
                game.goToPreviousState();
            }

            if (getModel().getSelectedButton().getName().contains("AND")) { // save and leave to main menu
                Save save = game.getSave();
                SavesParser savesParser = new SavesParser();
                try {
                    if (savesParser.writeSave(save)) {
                        game.setState(new TitleMenuState(new TitleMenu()));
                    } else {
                        System.out.println("ERROR while saving!");
                    }
                } catch (IOException e) {
                    System.out.println("ERROR while saving!");
                    throw new RuntimeException(e);
                }
            }

            if (getModel().getSelectedButton().getName().contains("WITHOUT")) { // leave to main menu without saving
                game.setState(new TitleMenuState(new TitleMenu()));
            }
        }
    }
}