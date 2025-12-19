package model.menus.saves;

import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
import model.menus.Menu;

import java.util.Arrays;
import java.util.List;

public class SaveBeforeClose extends Menu {
    public SaveBeforeClose() {
        super(List.of("ARE YOU SURE YOU WANT TO QUIT?"));

        this.options = Arrays.asList(
                new OptionButton("NO. GO BACK", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("YES. SAVE AND QUIT", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("YES. QUIT WITHOUT SAVING", TextColor.ANSI.GREEN, TextColor.ANSI.RED)
        );

        this.setSelectedButton(0);
    }
}
