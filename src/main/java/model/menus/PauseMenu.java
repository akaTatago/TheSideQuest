package model.menus;

import com.googlecode.lanterna.TextColor;
import model.OptionButton;

import java.util.Arrays;

public class PauseMenu extends Menu{
    public PauseMenu() {
        super(Arrays.asList("P A U S E D"));

        this.options= Arrays.asList(
                new OptionButton("RESUME", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("TITLE MENU", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("SAVE AND EXIT", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("EXIT", TextColor.ANSI.GREEN, TextColor.ANSI.RED)
        );

        this.setSelectedButton(0);
    }
}
