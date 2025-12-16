package controller.saves;

import controller.Controller;
import model.Game;
import model.enums.Command;
import model.menus.saves.LoadSave;
import model.menus.saves.NewSave;
import model.menus.saves.SelectSave;
import model.menus.TitleMenu;
import model.world.World;
import states.PlayingState;
import states.TitleMenuState;
import states.saves.LoadSaveState;
import states.saves.NewSaveState;

public class SelectSaveController extends Controller<SelectSave> {
    public SelectSaveController(SelectSave model) {
        super(model);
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
                game.setState(new NewSaveState(new NewSave()));
            }

            if (getModel().getSelectedButton().getName().equals("LOAD SAVE")) {
                game.setState(new LoadSaveState(new LoadSave()));
            }

            if (getModel().getSelectedButton().getName().equals("GO BACK")) {
             game.setState(new TitleMenuState(new TitleMenu()));
            }
        }
    }
}