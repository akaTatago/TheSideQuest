package model.menus.saves;

import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
import model.menus.Menu;
import model.saves.SavesParser;

import java.util.Arrays;
import java.util.List;

public class SelectSave extends Menu {
    public SelectSave() {
        super(List.of("S A V E   S E L E C T O R"));

        SavesParser savesParser = new SavesParser();
        boolean hasSaves = savesParser.hasSaves();

        this.options= Arrays.asList(
                new OptionButton("NEW SAVE", TextColor.ANSI.GREEN, TextColor.ANSI.RED),
                new OptionButton("LOAD SAVE", TextColor.ANSI.GREEN, TextColor.ANSI.RED, hasSaves),
                new OptionButton("GO BACK", TextColor.ANSI.GREEN, TextColor.ANSI.RED)
        );

        this.setSelectedButton(0);
    }
}
