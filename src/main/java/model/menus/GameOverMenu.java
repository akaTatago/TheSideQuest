package model.menus;

import com.googlecode.lanterna.TextColor;
import model.OptionButton;

import java.util.Arrays;

public class GameOverMenu extends Menu{
    public GameOverMenu() {
        super(Arrays.asList("G A M E  O V E R"));

        this.options= Arrays.asList(
                new OptionButton("LOAD SAVE", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("TITLE MENU", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("EXIT", TextColor.ANSI.GREEN, TextColor.ANSI.RED)
        );

        this.setSelectedButton(0);
    }
}
