package model.quests;

import model.Inventory;
import model.quests.FindQuest;
import model.quests.QuestState;
import model.quests.Reward;
import model.world.elements.item.Item;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FindQuestTest {

    @Mock
    private Item itemMock;
    @Mock
    private Reward rewardMock;
    @Mock
    private Inventory inventoryMock;

    private final String TITLE = "Find Apple";
    private final String DESC = "Find 5 Apples";
    private final int TOTAL_AMOUNT = 5;

    @Test
    void testConstructorAndGetters() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, itemMock, TOTAL_AMOUNT);

        assertEquals(itemMock, quest.getItem());
        assertEquals(TOTAL_AMOUNT, quest.getAmountLeft());
        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
    }

    @Test
    void testToString() {
        when(itemMock.getName()).thenReturn("Golden Apple");
        FindQuest quest = new FindQuest(TITLE, DESC, itemMock, 3);

        assertEquals("FindQuest: Find 3 Golden Apples.", quest.toString());
    }

    @Test
    void testObjective() {
        when(itemMock.getName()).thenReturn("Apple");
        FindQuest quest = new FindQuest(TITLE, DESC, itemMock, 1);
        assertEquals("1x Apple", quest.objective());

        FindQuest questMultiple = new FindQuest(TITLE, DESC, itemMock, 2);
        assertEquals("2x Apples", questMultiple.objective());
    }

    @Test
    void testCollectedItemDecrementsAmount() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.IN_PROGRESS, itemMock, 5);

        quest.collectedItem();

        assertEquals(4, quest.getAmountLeft());
    }

    @Test
    void testCollectedItemIgnoredIfNotInProgress() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.UNASSIGNED, itemMock, 5);

        quest.collectedItem();

        assertEquals(5, quest.getAmountLeft());
    }

    @Test
    void testNextStateFromUnassignedWithFullInventory() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.UNASSIGNED, rewardMock, itemMock, 10);
        when(inventoryMock.getItemAmount(itemMock)).thenReturn(10);

        quest.nextState(inventoryMock);

        assertEquals(0, quest.getAmountLeft());
        assertEquals(QuestState.CLAIM_REWARD, quest.getCurrentState());
    }

    @Test
    void testNextStateFromUnassignedWithPartialInventory() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.UNASSIGNED, itemMock, 10);
        when(inventoryMock.getItemAmount(itemMock)).thenReturn(4);

        quest.nextState(inventoryMock);

        assertEquals(6, quest.getAmountLeft());
        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
    }

    @Test
    void testNextStateFromUnassignedWithEmptyInventory() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.UNASSIGNED, itemMock, 5);
        when(inventoryMock.getItemAmount(itemMock)).thenReturn(0);

        quest.nextState(inventoryMock);

        assertEquals(5, quest.getAmountLeft());
        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
    }

    @Test
    void testNextStateFromInProgressToReward() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, itemMock, 0);

        quest.nextState(inventoryMock);

        assertEquals(QuestState.CLAIM_REWARD, quest.getCurrentState());
    }

    @Test
    void testNextStateFromInProgressToTalkToNPC() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.IN_PROGRESS, null, itemMock, 0);

        quest.nextState(inventoryMock);

        assertEquals(QuestState.TALK_TO_NPC, quest.getCurrentState());
    }

    @Test
    void testNextStateToCompleted() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.CLAIM_REWARD, rewardMock, itemMock, 0);
        quest.nextState(inventoryMock);
        assertEquals(QuestState.COMPLETED, quest.getCurrentState());

        quest.setCurrentState(QuestState.CLAIM_REWARD);
        quest.nextState(inventoryMock);
        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
    }

    @Test
    void testConstructorWithReward() {
        FindQuest quest = new FindQuest(TITLE, DESC, rewardMock, itemMock, TOTAL_AMOUNT);
        assertEquals(rewardMock, quest.getReward());
        assertEquals(itemMock, quest.getItem());
        assertEquals(TOTAL_AMOUNT, quest.getAmountLeft());
        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
    }

    @Test
    void testSetItem() {
        FindQuest quest = new FindQuest(TITLE, DESC, itemMock, TOTAL_AMOUNT);
        Item newItem = mock(Item.class);
        quest.setItem(newItem);
        assertEquals(newItem, quest.getItem());
    }

    @Test
    void testNextStateToTalkToNPC() {
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.IN_PROGRESS, null, itemMock, 0);
        quest.nextState(inventoryMock);
        assertFalse(quest.hasReward());
        assertEquals(QuestState.TALK_TO_NPC, quest.getCurrentState());
    }

    @Test
    void testToStringWithOneItem() {
        when(itemMock.getName()).thenReturn("Golden Apple");
        FindQuest quest = new FindQuest("title", "desc", QuestState.IN_PROGRESS, rewardMock, itemMock, 1);

        assertEquals("FindQuest: Find 1 Golden Apple.", quest.toString());

        FindQuest quest2 = new FindQuest("title", "desc", QuestState.CLAIM_REWARD, rewardMock, itemMock, 0);
        quest2.setOwnerName("Bob");

        assertEquals("FindQuest: Claim your reward with Bob!", quest2.toString());
    }
}