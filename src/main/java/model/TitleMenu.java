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
        this.selectedButtonIndex = 0;
    }
}
