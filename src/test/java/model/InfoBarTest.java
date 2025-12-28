package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InfoBarTest {

    @Test
    void testConstructorAndGetters() {

        InfoBar infoBar = new InfoBar(100, "Kill the Dragon");


        assertEquals(100, infoBar.getHealth());
        assertEquals("Kill the Dragon", infoBar.getQuest());
    }

    @Test
    void testSetters() {

        InfoBar infoBar = new InfoBar(50, "Initial Quest");


        infoBar.setHealth(80);
        infoBar.setQuest("Find the Key");


        assertEquals(80, infoBar.getHealth());
        assertEquals("Find the Key", infoBar.getQuest());
    }
}