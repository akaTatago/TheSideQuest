package controller.saves;

import controller.Controller;
import model.Game;
import model.saves.Save;
import model.enums.Command;
import model.menus.saves.LoadSave;
import model.saves.SavesParser;
import model.world.World;
import states.PlayingState;

import java.io.IOException;

public class LoadSaveController extends Controller<LoadSave> {
    public LoadSaveController(LoadSave loadSave) {
        super(loadSave);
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

        if(command == Command.BACK) {
            game.goToPreviousState();
        }

        if (command == Command.SELECT) {
            if (!getModel().getSelectedButton().isSelectable()) return;

            if (getModel().getSelectedButton().getName().equals("GO BACK")) {
                game.goToPreviousState();

            } else { // Button refers to a save file
                int windowWidth = game.getGui().getColumns();
                int windowHeight = game.getGui().getRows();

                String saveFile = getModel().getSelectedButton().getName();

                SavesParser savesParser = new SavesParser();
                Save save = new Save(saveFile);
                try {
                    save = savesParser.load(save.getSaveFile());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                game.setSave(save);
                game.setState(new PlayingState(new World(3, 3, windowWidth, windowHeight, save), game.getGui()));
                //FIXME
            }
        }
    }
}