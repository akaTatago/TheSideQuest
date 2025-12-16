package controller;

import model.Game;
import model.menus.saves.SaveBeforeMenu;
import model.saves.Save;
import model.menus.PauseMenu;
import model.menus.TitleMenu;
import model.enums.Command;
import model.menus.saves.SaveBeforeClose;
import model.saves.SavesParser;
import model.world.World;
import states.PlayingState;
import states.TitleMenuState;
import states.saves.SaveBeforeCloseState;
import states.saves.SaveBeforeMenuState;

import java.io.IOException;

public class PauseMenuController extends Controller<PauseMenu> {
    private final World world;
    private Save save;

    public PauseMenuController(PauseMenu menu, World world) {
        super(menu);
        this.world = world;
    }

    @Override
    public void update(Game game, Command command) {
        if (command == Command.CLOSE_GAME || command == Command.FORCE_CLOSE_GAME) {
            game.setState(new SaveBeforeCloseState(new SaveBeforeClose()));
        }
        else if (command == Command.DOWN) {
            getModel().setSelectedButtonNext();
        }
        else if (command == Command.UP) {
            getModel().setSelectedButtonPrevious();
        }
        else if (command == Command.BACK) {
            game.goToPreviousState();
        }
        else if (command == Command.SELECT) {
            String action = getModel().getSelectedButton().getName();

            if (action.equals("RESUME")) {
                game.setState(new PlayingState(world, game.getGui()));
            }
            else if (action.equals("TITLE MENU")) {
                game.setState(new SaveBeforeMenuState(new SaveBeforeMenu()));
            }
            else if (action.equals("SAVE AND EXIT")) {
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
                // FIXME add confirmation
                // fixme add save to other savefile option
            }
            else if (action.equals("EXIT")) {
                game.setState(new SaveBeforeCloseState(new SaveBeforeClose()));
            }
        }
    }
}