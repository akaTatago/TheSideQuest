package model.menus.saves;

import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
import model.menus.Menu;

import java.util.Arrays;
import java.util.List;

public class SaveBeforeMenu extends Menu {
    public SaveBeforeMenu() {
        super(List.of("ARE YOU SURE YOU WANT TO LEAVE TO THE MENU?"));

        this.options = Arrays.asList(
                new OptionButton("NO. GO BACK", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("YES. SAVE AND GO TO THE MENU", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("YES. GO TO THE MENU WITHOUT SAVING", TextColor.ANSI.GREEN, TextColor.ANSI.RED)
        );

        this.setSelectedButton(0);
    }
}
