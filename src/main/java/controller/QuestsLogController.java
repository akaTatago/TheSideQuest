package controller;

import model.Game;
import model.enums.Command;
import model.menus.QuestsLog;
import model.world.World;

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
        }
    }
}
