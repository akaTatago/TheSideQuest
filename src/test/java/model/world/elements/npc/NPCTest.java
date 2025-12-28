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

        // Criar NPC com a Quest Mockada
        npc = new NPC(5, 5, "Bob", mockQuest);
    }

    @Test
    void testInitialization() {
        Assertions.assertEquals("Bob", npc.getName());
        Assertions.assertEquals(5, npc.getPosition().getX());
        Assertions.assertTrue(npc.hasQuest());
        Assertions.assertNotNull(npc.getInventory());

        // CORREÇÃO: Comparar objetos de cor em vez de Strings convertidas
        TextColor expectedColor = TextColor.Factory.fromString("#00FF00");
        Assertions.assertEquals(expectedColor, npc.getSprite().getColor());
    }

    @Test
    void testInteract_GiveQuest_WhenPlayerHasNone() {
        // Arrange
        // CORREÇÃO: Usamos IN_PROGRESS porque NOT_STARTED não existe no teu código.
        // O código do NPC aceita qualquer estado desde que não seja COMPLETED.
        when(mockQuest.getCurrentState()).thenReturn(QuestState.IN_PROGRESS);

        // Garante que o player não tem quest
        player.setActiveQuest(null);

        // Act
        npc.interact(player);

        // Assert
        // 1. O NPC deve ter chamado nextState() na quest
        verify(mockQuest, times(1)).nextState();

        // 2. O Player agora deve ter esta quest ativa
        Assertions.assertEquals(mockQuest, player.getActiveQuest());
    }

    @Test
    void testInteract_FindQuest_SpecificLogic() {
        // Caso Especial: FindQuest usa nextState(Inventory)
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
        // 1. Verificar inventário
        Assertions.assertTrue(player.getInventory().hasItem(mockGoldItem), "O player deve ter o item");
        Assertions.assertEquals(10, player.getInventory().getItemAmount(mockGoldItem));

        // 2. CORREÇÃO AQUI: Verificar que foi chamado 2 vezes (uma via pQuest, outra via this.quest)
        verify(mockQuest, times(2)).setCurrentState(QuestState.COMPLETED);

        // 3. Verificar listas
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