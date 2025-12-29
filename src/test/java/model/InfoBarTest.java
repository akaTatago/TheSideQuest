package model;

import model.quests.Quest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class InfoBarTest {
    private InfoBar infoBar;
    private Quest questMock;

    @BeforeEach
    void setUp() {
        questMock = Mockito.mock(Quest.class);
        infoBar = new InfoBar(100);
    }

    @Test
    void testConstructors() {

        InfoBar bar1 = new InfoBar(80);
        assertEquals(80, bar1.getHealth());
        assertNull(bar1.getQuest());
        assertFalse(bar1.hasLongSword());

        InfoBar bar2 = new InfoBar(100, questMock);
        assertEquals(questMock, bar2.getQuest());

        InfoBar bar3 = new InfoBar(50, questMock, true);
        assertTrue(bar3.hasLongSword());
    }

    @Test
    void testHealthManagement() {
        infoBar.setHealth(40);
        assertEquals(40, infoBar.getHealth());

        infoBar.setHealth(0);
        assertEquals(0, infoBar.getHealth());
    }

    @Test
    void testQuestManagement() {

        infoBar.setQuest(questMock);
        assertEquals(questMock, infoBar.getQuest());


        infoBar.clearQuest();
        assertNull(infoBar.getQuest(), "A quest deve ser null após o clearQuest");
    }

    @Test
    void testLongSwordToggle() {
        infoBar.setHasLongSword(true);
        assertTrue(infoBar.hasLongSword());

        infoBar.setHasLongSword(false);
        assertFalse(infoBar.hasLongSword());
    }
}