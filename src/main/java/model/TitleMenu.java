package model;

import com.googlecode.lanterna.TextColor;

import java.util.ArrayList;
import java.util.List;

public class TitleMenu extends Menu{
    public TitleMenu() {
        OptionButton s = new OptionButton("  Start  ", TextColor.ANSI.WHITE, TextColor.ANSI.GREEN);
        OptionButton e = new OptionButton("  Exit  ", TextColor.ANSI.WHITE, TextColor.ANSI.GREEN);
        List<OptionButton> l = new ArrayList<>();
        l.add(s);
        l.add(e);
        this.options = l;
        this.selectedButton = options.get(0);
    }

    @Override
    public void update(Game game, Command command) {
        if(selectedButton == options.get(0)) {
            if(command == Command.DOWN){
                selectedButton = options.get(1);
            }
        }
        else if(selectedButton == options.get(1)) {
            if (command == Command.UP) {
                selectedButton = options.getFirst();
            }
        }

        if(command == Command.CLOSE_GAME) {
            game.setState(null);
        }
    }
}
