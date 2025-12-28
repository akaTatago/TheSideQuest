package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {


    static class MenuStub extends Menu {
        public MenuStub(List<OptionButton> buttons) {
            super(Arrays.asList("Test Menu"));
            this.options = buttons;

            this.setSelectedButton(0);
        }
    }

    private MenuStub menu;
    private OptionButton btn1;
    private OptionButton btn2;
    private OptionButton btn3;

    @BeforeEach
    void setUp() {

        btn1 = new OptionButton("Btn1", TextColor.ANSI.WHITE, TextColor.ANSI.RED);
        btn2 = new OptionButton("Btn2", TextColor.ANSI.WHITE, TextColor.ANSI.RED);
        btn3 = new OptionButton("Btn3", TextColor.ANSI.WHITE, TextColor.ANSI.RED);


        btn1.setSelectable(true);
        btn2.setSelectable(true);
        btn3.setSelectable(true);

        menu = new MenuStub(Arrays.asList(btn1, btn2, btn3));
    }

    @Test
    void testInitialState() {
        assertEquals(0, menu.getSelectedButtonIndex());
        assertEquals(btn1, menu.getSelectedButton());
        assertEquals("Test Menu", menu.getTitle().get(0));
    }

    @Test
    void testSetSelectedButton() {
        menu.setSelectedButton(2);

        assertEquals(2, menu.getSelectedButtonIndex());
        assertEquals(btn3, menu.getSelectedButton());
    }



    @Test
    void testNextSimple() {

        menu.setSelectedButtonNext();
        assertEquals(1, menu.getSelectedButtonIndex());
        assertEquals(btn2, menu.getSelectedButton());


        menu.setSelectedButtonNext();
        assertEquals(2, menu.getSelectedButtonIndex());
    }

    @Test
    void testNextBoundary() {

        menu.setSelectedButton(2);


        menu.setSelectedButtonNext();


        assertEquals(2, menu.getSelectedButtonIndex());
    }

    @Test
    void testNextSkipsUnselectable() {

        btn2.setSelectable(false);


        menu.setSelectedButton(0);


        menu.setSelectedButtonNext();

        assertEquals(2, menu.getSelectedButtonIndex());
        assertEquals(btn3, menu.getSelectedButton());
    }

    @Test
    void testNextStaysIfPathBlocked() {

        btn3.setSelectable(false);
        menu.setSelectedButton(1);

        menu.setSelectedButtonNext();


        assertEquals(1, menu.getSelectedButtonIndex());
    }



    @Test
    void testPreviousSimple() {
        menu.setSelectedButton(2);


        menu.setSelectedButtonPrevious();
        assertEquals(1, menu.getSelectedButtonIndex());


        menu.setSelectedButtonPrevious();
        assertEquals(0, menu.getSelectedButtonIndex());
    }

    @Test
    void testPreviousBoundary() {
        menu.setSelectedButton(0);


        menu.setSelectedButtonPrevious();


        assertEquals(0, menu.getSelectedButtonIndex());
    }

    @Test
    void testPreviousSkipsUnselectable() {

        btn2.setSelectable(false);


        menu.setSelectedButton(2);


        menu.setSelectedButtonPrevious();


        assertEquals(0, menu.getSelectedButtonIndex());
        assertEquals(btn1, menu.getSelectedButton());
    }
}