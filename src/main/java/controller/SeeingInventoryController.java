package controller;

import model.Game;
import model.enums.Command;
import model.menus.SeeingInventory;
import model.world.World;
import states.PlayingState;

public class SeeingInventoryController extends Controller<SeeingInventory> {
    private final World world;

    public SeeingInventoryController(SeeingInventory menu, World world) {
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

            if (action.equals("GO BACK")) {
                game.setState(new PlayingState(world, game.getGui()));
            }
        }
    }
}