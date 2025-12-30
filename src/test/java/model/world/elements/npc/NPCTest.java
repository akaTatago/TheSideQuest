package model.world.elements.npc;

import com.googlecode.lanterna.TextColor; // Import necessário para a cor
import model.Inventory;
import model.quests.FindQuest;
import model.quests.Quest;
import model.quests.QuestState;
import model.quests.Reward;
import model.world.elements.item.Item;
import model.world.elements.player.PlayerCharacter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class NPCTest {

    private NPC npc;
    private PlayerCharacter player;
    private Quest mockQuest;

    @BeforeEach
    void setUp() {
        // Mocks
        mockQuest = Mockito.mock(Quest.class);
        player = new PlayerCharacter(0, 0);

        // Generate an NPC with Mocked Quest
        npc = new NPC(5, 5, "Bob", mockQuest);
    }

    @Test
    void testInitialization() {
        Assertions.assertEquals("Bob", npc.getName());
        Assertions.assertEquals(5, npc.getPosition().getX());
        Assertions.assertTrue(npc.hasQuest());
        Assertions.assertNotNull(npc.getInventory());

        TextColor expectedColor = TextColor.Factory.fromString("#00FF00");
        Assertions.assertEquals(expectedColor, npc.getSprite().getColor());
    }

    @Test
    void testInteract_GiveQuest_WhenPlayerHasNone() {
        when(mockQuest.getCurrentState()).thenReturn(QuestState.IN_PROGRESS);

        // Player must not have any quest yet
        player.setActiveQuest(null);

        // Act
        npc.interact(player);

        // Assert
        // 1. nextState() must have been called in Quest by NPC
        verify(mockQuest, times(1)).nextState();

        // 2. Player must now have this Quest as its ActiveQuest
        Assertions.assertEquals(mockQuest, player.getActiveQuest());
    }

    @Test
    void testInteract_FindQuest_SpecificLogic() {
        FindQuest mockFindQuest = Mockito.mock(FindQuest.class);
        NPC npcFind = new NPC(5, 5, "Alice", mockFindQuest);

        player.setActiveQuest(null);

        // Act
        npcFind.interact(player);

        // Assert
        verify(mockFindQuest, times(1)).nextState(any(Inventory.class));
        Assertions.assertEquals(mockFindQuest, player.getActiveQuest());
    }

    @Test
    void testInteract_QuestInProgress_DoNothing() {
        // Arrange
        when(mockQuest.getTitle()).thenReturn("Kill Rats");
        when(mockQuest.getOwnerName()).thenReturn("Bob");
        when(mockQuest.getCurrentState()).thenReturn(QuestState.IN_PROGRESS);

        player.setActiveQuest(mockQuest);

        // Act
        npc.interact(player);

        // Assert
        verify(mockQuest, never()).setCurrentState(QuestState.COMPLETED);
        Assertions.assertNotNull(player.getActiveQuest());
    }

    @Test
    void testInteract_ClaimReward_And_Complete() {
        // Arrange
        when(mockQuest.getTitle()).thenReturn("Kill Rats");
        when(mockQuest.getOwnerName()).thenReturn("Bob");
        when(mockQuest.getCurrentState()).thenReturn(QuestState.CLAIM_REWARD);

        Item mockGoldItem = Mockito.mock(Item.class);
        when(mockGoldItem.getName()).thenReturn("Gold");

        Reward reward = new Reward(mockGoldItem, 10);
        when(mockQuest.getReward()).thenReturn(reward);

        player.setActiveQuest(mockQuest);

        // Act
        npc.interact(player);

        // Assert
        // 1. Check the inventory
        Assertions.assertTrue(player.getInventory().hasItem(mockGoldItem), "Player must have the item");
        Assertions.assertEquals(10, player.getInventory().getItemAmount(mockGoldItem));

        // 2. Check that the method has been called twice
        verify(mockQuest, times(2)).setCurrentState(QuestState.COMPLETED);

        // 3. Checks
        Assertions.assertNull(player.getActiveQuest());
        Assertions.assertTrue(player.getCompletedQuests().contains(mockQuest));
    }

    @Test
    void testInteract_IgnoreWrongQuest() {
        // Arrange
        Quest otherQuest = Mockito.mock(Quest.class);
        when(otherQuest.getTitle()).thenReturn("Save Princess");
        when(otherQuest.getOwnerName()).thenReturn("King");

        player.setActiveQuest(otherQuest);

        // Act
        npc.interact(player);

        // Assert
        verify(mockQuest, never()).setCurrentState(any());
        verify(otherQuest, never()).setCurrentState(any());
        Assertions.assertEquals(otherQuest, player.getActiveQuest());
    }
}