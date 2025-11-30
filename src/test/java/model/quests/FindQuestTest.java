package model.quests;

import model.elements.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FindQuestTest {
    private FindQuest quest;
    private Item item;

    @BeforeEach
    void setup() {
        item = new Item("happiness");
        quest = new FindQuest("Find happiness", 1, 0, item);
    }

    @Test
    void testConstructorInitializesDescription() {
        assertEquals("Find happiness", quest.getDescription());
    }

    @Test
    void testConstructorInitializesGoal() {
        assertEquals(1, quest.getGoal());
    }

    @Test
    void testConstructorInitializesCurrentState() {
        assertEquals(0, quest.getCurrentState());
    }

    @Test
    void testConstructorInitializesItem() {
        assertEquals(item, quest.getItem());
    }

    @Test
    void testSetItem() {
        Item newItem = new Item("love");
        quest.setItem(newItem);

        assertEquals(newItem, quest.getItem());
    }
}
