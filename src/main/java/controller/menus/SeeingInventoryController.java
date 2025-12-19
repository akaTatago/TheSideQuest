package controller.menus;

import controller.Controller;
import game.Game;
import model.enums.Command;
import model.menus.SeeingInventory;
import model.menus.saves.SaveBeforeClose;
import model.world.World;
import states.saves.SaveBeforeCloseState;

public class SeeingInventoryController extends Controller<SeeingInventory> {
    private final World world;

    public SeeingInventoryController(SeeingInventory menu, World world) {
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

            if (action.equals("GO BACK")) {
                game.goToPreviousState();
            }
        }
    }
}