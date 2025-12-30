package model.menus.saves;

import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class SaveBeforeCloseTest {

    @Test
    void testMenuTitleAndSize() {

        SaveBeforeClose menu = new SaveBeforeClose();

        Assertions.assertEquals("ARE YOU SURE YOU WANT TO QUIT?", menu.getTitle().get(0));


        Assertions.assertEquals(3, menu.getOptions().size(), "This menu must have exactly 3 options");
    }

    @Test
    void testButtonNames() {

        SaveBeforeClose menu = new SaveBeforeClose();
        List<OptionButton> options = menu.getOptions();


        Assertions.assertEquals("NO. GO BACK", options.get(0).getName());
        Assertions.assertEquals("YES. SAVE AND QUIT", options.get(1).getName());
        Assertions.assertEquals("YES. QUIT WITHOUT SAVING", options.get(2).getName());
    }

    @Test
    void testButtonColors() {

        SaveBeforeClose menu = new SaveBeforeClose();
        OptionButton firstButton = menu.getOptions().get(0);


        Assertions.assertEquals(TextColor.ANSI.GREEN, firstButton.getColor(), "The 'normal' color must be green.");

        Assertions.assertEquals(TextColor.ANSI.RED, firstButton.getSelectedColor(), "The 'selected' color must be red.");
    }

    @Test
    void testInitialSelection() {

        SaveBeforeClose menu = new SaveBeforeClose();

        Assertions.assertEquals(0, menu.getSelectedButtonIndex());
        Assertions.assertEquals("NO. GO BACK", menu.getSelectedButton().getName());
    }

    @Test
    void testNavigation() {

        SaveBeforeClose menu = new SaveBeforeClose();


        Assertions.assertEquals(0, menu.getSelectedButtonIndex());

        menu.setSelectedButtonNext();
        Assertions.assertEquals(1, menu.getSelectedButtonIndex());
        Assertions.assertEquals("YES. SAVE AND QUIT", menu.getSelectedButton().getName());
    }
}