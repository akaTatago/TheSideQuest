package controller.saves;

import controller.Controller;
import model.Game;
import model.Save;
import model.enums.Command;
import model.menus.TitleMenu;
import model.menus.saves.LoadSave;
import model.menus.saves.SelectSave;
import model.world.SavesParser;
import model.world.World;
import states.PlayingState;
import states.State;
import states.TitleMenuState;
import states.saves.SelectSaveState;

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

        if(command == Command.CLOSE_GAME) {
            game.setState(null);
        }

        SelectSaveState backState = new SelectSaveState(new SelectSave());

        if(command == Command.BACK) {
            game.setState(backState);
        }

        if (command == Command.SELECT) {
            if (!getModel().getSelectedButton().isSelectable()) return;

            if (getModel().getSelectedButton().getName().equals("GO BACK")) {
                game.setState(backState);

            } else { // Button refers to a save file
                int windowWidth = game.getGui().getWidth();
                int windowHeight = game.getGui().getHeight();

                String saveFile = getModel().getSelectedButton().getName();

                SavesParser savesParser = new SavesParser();
                Save save = new Save(saveFile);
                try {
                    save = savesParser.load(saveFile);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                game.setState(new PlayingState(new World(3, 3, windowWidth, windowHeight, save), game.getGui(), save));
                //FIXME
            }
        }
    }
}