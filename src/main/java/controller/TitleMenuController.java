package controller;

import model.enums.Command;
import model.Game;
import model.TitleMenu;
import states.PlayingState;
import model.world.World;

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


        if (command == Command.SELECT) {
            int windowWidth = game.getGui().getWidth();
            int windowHeight = game.getGui().getHeight();

             if (getModel().getSelectedButton().getName().equals("  Start  ")) {
                 game.setState(new PlayingState(new World(3, 3, windowWidth, windowHeight), game.getGui()));

             }
             if (getModel().getSelectedButton().getName().equals("  Exit  ")) {
                 game.setState(null);
             }
        }
    }
}