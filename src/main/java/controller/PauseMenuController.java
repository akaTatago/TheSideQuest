package controller;

import model.Game;
import model.Save;
import model.menus.PauseMenu;
import model.menus.TitleMenu;
import model.enums.Command;
import model.world.SavesParser;
import model.world.World;
import states.PlayingState;
import states.TitleMenuState;

import java.io.IOException;

public class PauseMenuController extends Controller<PauseMenu> {
    private final World world;
    private Save save;

    public PauseMenuController(PauseMenu menu, World world, Save save) {
        super(menu);
        this.world = world;
        this.save = save;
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
                game.setState(new PlayingState(world, game.getGui(), save));
            }
            else if (action.equals("TITLE MENU")) {
                game.setState(new TitleMenuState(new TitleMenu()));
                // FIXME add "Are you sure you want to leave. Unsaved progress may be lost" or something
            }
            else if (action.equals("SAVE AND EXIT")) {
                SavesParser savesParser = new SavesParser();
                try {
                    if (savesParser.newSave(save)) {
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
                game.setState(null);
            }
        }
    }
}