package model.menus.saves;

import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
import model.menus.Menu;
import model.saves.SavesParser;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LoadSave extends Menu {
    public LoadSave() {
        super(List.of("SELECT A SAVE TO LOAD"));

        SavesParser savesParser = new SavesParser();
        List<String> saves = new ArrayList<>();
        try {
            saves = savesParser.listSaves();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        options = new ArrayList<>();

        options.add(new OptionButton(
                "GO BACK",
                TextColor.ANSI.GREEN,
                TextColor.ANSI.RED
        ));

        options.addAll(saves.stream()
                .map(name -> new OptionButton(
                        name.replace(".save", ""),
                        TextColor.ANSI.WHITE,
                        TextColor.ANSI.WHITE_BRIGHT
                ))
                .toList());

        this.setSelectedButton(0);
    }
}
