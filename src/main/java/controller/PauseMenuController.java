package controller;

import model.Game;
import model.menus.PauseMenu;
import model.menus.TitleMenu;
import model.enums.Command;
import model.world.World;
import states.PlayingState;
import states.TitleMenuState;

public class PauseMenuController extends Controller<PauseMenu> {
    private final World world;

    public PauseMenuController(PauseMenu menu, World world) {
        super(menu);
        this.world = world;
    }

    @Override
    public void update(Game game, Command command) {
        if (command == Command.CLOSE_GAME) {
            game.setState(null);
            return;
        }
        else if (command == Command.DOWN) {
            getModel().setSelectedButtonNext();
        }
        else if (command == Command.UP) {
            getModel().setSelectedButtonPrevious();
        }
        else if (command == Command.SELECT) {
            String action = getModel().getSelectedButton().getName();

            if (action.equals("RESUME")) {
                game.setState(new PlayingState(world, game.getGui()));
            }
            else if (action.equals("TITLE MENU")) {
                game.setState(new TitleMenuState(new TitleMenu()));
            }
            else if (action.equals("SAVE AND EXIT")) {
                //mecanica de save
                game.setState(null);
            }
            else if (action.equals("EXIT")) {
                game.setState(null);
            }
        }
    }
}