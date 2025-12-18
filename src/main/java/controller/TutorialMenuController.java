package controller;

import model.Game;
import model.menus.TitleMenu;
import model.menus.TutorialMenu;
import model.enums.Command;
import states.TitleMenuState;

public class TutorialMenuController extends Controller<TutorialMenu> {

    public TutorialMenuController(TutorialMenu model) {
        super(model);
    }

    @Override
    public void update(Game game, Command command) {
        // Se selecionar EXIT ou carregar em ESC, volta ao Menu Principal
        if (command == Command.SELECT || command == Command.BACK) {
            game.setState(new TitleMenuState(new TitleMenu()));
        }

        if (command == Command.FORCE_CLOSE_GAME) {
            game.setState(null);
        }
    }
}