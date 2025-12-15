package model.menus;

import com.googlecode.lanterna.TextColor;
import model.OptionButton;
import model.inventory.Inventory;

import java.util.*;

public class SeeingInventory extends Menu{
    public SeeingInventory(Inventory inventory) {
        super(Arrays.asList("I N V E N T O R Y"));

        this.options = new ArrayList<>(Arrays.asList(
                new OptionButton("GO BACK", TextColor.ANSI.GREEN, TextColor.ANSI.RED)
        ));

        if (inventory.isEmpty()) {
            this.options.add(
                    new OptionButton("Nothing to see here...", TextColor.ANSI.WHITE, TextColor.ANSI.WHITE_BRIGHT));
        } else {
            List<AbstractMap.SimpleEntry<String, Integer>> enumerateItems = inventory.enumerateItems();
            enumerateItems.sort(Comparator.comparing(AbstractMap.SimpleEntry::getKey)); // Sort alphabetically
            for (AbstractMap.SimpleEntry<String, Integer> par : enumerateItems) {
                this.options.add(
                        new OptionButton(par.getKey() + "->" + par.getValue(),
                                TextColor.ANSI.WHITE,
                                TextColor.ANSI.WHITE_BRIGHT
                        ));
            }
        }

        this.setSelectedButton(0);
    }
}
