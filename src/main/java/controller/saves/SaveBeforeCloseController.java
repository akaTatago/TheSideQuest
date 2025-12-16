package controller.saves;

import controller.Controller;
import model.Game;
import model.saves.Save;
import model.enums.Command;
import model.menus.saves.SaveBeforeClose;
import model.saves.SavesParser;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SaveBeforeCloseController extends Controller<SaveBeforeClose> {
    public SaveBeforeCloseController(SaveBeforeClose model) {
        super(model);
    }

    public void update(Game game, Command command) {
        if (command == Command.FORCE_CLOSE_GAME) { // The window was closed via X button
            Save save = game.getSave();

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

            save.setSaveFile(save.getSaveName() + "_autosave_force_close_" + timestamp);

            SavesParser savesParser = new SavesParser();
            try {
                if (savesParser.writeSave(save)) {
                    game.setState(null);
                } else {
                    System.out.println("ERROR while saving!");
                }
            } catch (IOException e) {
                System.out.println("ERROR while saving!");
                throw new RuntimeException(e);
            }
            game.setState(null);
        }

        if(command == Command.DOWN){
            getModel().setSelectedButtonNext();
        }

        if(command == Command.UP){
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

            if (getModel().getSelectedButton().getName().contains("AND")) { // quit and save
                Save save = game.getSave();
                SavesParser savesParser = new SavesParser();
                try {
                    if (savesParser.writeSave(save)) {
                        game.setState(null);
                    } else {
                        System.out.println("ERROR while saving!");
                    }
                } catch (IOException e) {
                    System.out.println("ERROR while saving!");
                    throw new RuntimeException(e);
                }
            }

            if (getModel().getSelectedButton().getName().contains("WITHOUT")) { // quit without saving
                game.setState(null);
            }
        }
    }
}