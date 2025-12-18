package model.menus;

import com.googlecode.lanterna.TextColor;
import model.OptionButton;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TitleMenu extends Menu {
    public TitleMenu() {

        super(Arrays.asList(
                " _____   _   _   _____           _____   _____   ____    _____   _____   _   _   _____   _____   _____  ",
                "|_   _| | | | | |  ___|         /  ___| |_   _| |  _ \\  |  ___| |  _  | | | | | |  ___| /  ___| |_   _| ",
                "  | |   | |_| | | |__           \\ `--.    | |   | | \\ \\ | |__   | | | | | | | | | |__   \\ `--.    | |   ",
                "  | |   |  _  | |  __|           `--. \\   | |   | | | | |  __|  | | | | | | | | |  __|   `--. \\   | |   ",
                "  | |   | | | | | |___          /\\__/ /  _| |_  | |_/ / | |___  \\ \\/_/  | |_| | | |___  /\\__/ /   | |   ",
                "  \\_/   \\_| |_/ \\____/          \\____/  |_____| |____/  \\____/   \\___/   \\___/  \\____/  \\____/    \\_/   "));
        this.options = Arrays.asList(new OptionButton("START", TextColor.ANSI.WHITE, TextColor.ANSI.GREEN),
                new OptionButton("EXIT", TextColor.ANSI.WHITE, TextColor.ANSI.GREEN),
                new OptionButton("TUTORIAL", TextColor.ANSI.WHITE, TextColor.ANSI.GREEN));
        this.setSelectedButton(0);
    }
}
