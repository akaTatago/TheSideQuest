package model.quests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class QuestTest {
    private Quest quest;

    @BeforeEach
    void setup() {
        quest = new Quest("Go outside", 1, 0);
    }

    @Test
    void testConstructorInitializesDescription() {
        assertEquals("Go outside", quest.getDescription());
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
    void testSetDescription() {
        quest.setDescription("Find happiness");
        assertEquals("Find happiness", quest.getDescription());
    }

    @Test
    void testSetGoal() {
        quest.setGoal(5);
        assertEquals(5, quest.getGoal());
    }

    @Test
    void testSetCurrentState() {
        quest.setCurrentState(3);
        assertEquals(3, quest.getCurrentState());
    }
}
