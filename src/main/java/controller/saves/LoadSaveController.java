package controller.saves;

import controller.Controller;
import model.Game;
import model.enums.Command;
import model.menus.TitleMenu;
import model.menus.saves.LoadSave;
import model.menus.saves.SelectSave;
import model.world.World;
import states.PlayingState;
import states.TitleMenuState;
import states.saves.SelectSaveState;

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

        if (command == Command.SELECT) {
            if (!getModel().getSelectedButton().isSelectable()) return;

            int windowWidth = game.getGui().getWidth();
            int windowHeight = game.getGui().getHeight();

            if (getModel().getSelectedButton().getName().equals("NEW SAVE")) {
                game.setState(new PlayingState(new World(3, 3, windowWidth, windowHeight), game.getGui()));
            }

            if (getModel().getSelectedButton().getName().equals("LOAD SAVE")) {
                game.setState(new PlayingState(new World(3, 3, windowWidth, windowHeight), game.getGui()));
            }

            if (getModel().getSelectedButton().getName().equals("GO BACK")) {
                game.setState(new SelectSaveState(new SelectSave()));
            }
        }
    }
}