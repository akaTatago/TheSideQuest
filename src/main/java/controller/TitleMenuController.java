package controller;

import model.Command;
import model.Game;
import model.TitleMenu;

public class TitleMenuController extends Controller<TitleMenu>{
    public TitleMenuController(TitleMenu model) {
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
    }
}
