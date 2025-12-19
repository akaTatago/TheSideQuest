package controller.menus;

import controller.Controller;
import game.Game;
import model.enums.Command;
import model.menus.QuestsLog;
import model.menus.saves.SaveBeforeClose;
import model.world.World;
import states.saves.SaveBeforeCloseState;

public class QuestsLogController extends Controller<QuestsLog> {
    private final World world;

    public QuestsLogController(QuestsLog menu, World world) {
        super(menu);
        this.world = world;
    }

    public void update(Game game, Command command) {
        if (command == Command.UP) {
            getModel().setSelectedButtonPrevious();
        } else if (command == Command.DOWN) {
            getModel().setSelectedButtonNext();
        } else if (command == Command.SELECT) {
            if(getModel().isExitSelected()){
                game.goToPreviousState();
            }
        } else if (command == Command.BACK){
            game.goToPreviousState();
        } else if(command == Command.CLOSE_GAME){
            game.setState(new SaveBeforeCloseState(new SaveBeforeClose()));
        } else if(command == Command.FORCE_CLOSE_GAME){
            game.setState(new SaveBeforeCloseState(new SaveBeforeClose()));
        }
    }
}
