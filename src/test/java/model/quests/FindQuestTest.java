package model.quests;

import model.Inventory;
import model.quests.FindQuest;
import model.quests.QuestState;
import model.quests.Reward;
import model.world.elements.item.Item;
import org.junit.jupiter.api.BeforeEach;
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

    // Variáveis auxiliares para os testes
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
        // Arrange
        when(itemMock.getName()).thenReturn("Golden Apple");
        FindQuest quest = new FindQuest(TITLE, DESC, itemMock, 3);

        // Act & Assert
        assertEquals("3x Golden Apple", quest.toString());
    }

    // --- TESTES DE collectedItem() ---

    @Test
    void testCollectedItemDecrementsAmount() {
        // Arrange
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.IN_PROGRESS, itemMock, 5);

        // Act
        quest.collectedItem();

        // Assert
        assertEquals(4, quest.getAmountLeft());
    }

    @Test
    void testCollectedItemIgnoredIfNotInProgress() {
        // Arrange
        // Se a quest ainda não começou (UNASSIGNED) ou já acabou, apanhar itens não deve contar
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.UNASSIGNED, itemMock, 5);

        // Act
        quest.collectedItem();

        // Assert
        assertEquals(5, quest.getAmountLeft()); // Mantém-se 5
    }

    // --- TESTES DE nextState(Inventory) ---

    @Test
    void testNextStateFromUnassignedWithFullInventory() {
        /* Cenário: Apanhamos a quest (UNASSIGNED), mas já temos
           todos os itens necessários no inventário.
           A quest deve ir logo para a fase de recompensa/falar com NPC. */

        // Arrange
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.UNASSIGNED, rewardMock, itemMock, 10);

        // Simulamos que o inventário JÁ tem 10 itens
        when(inventoryMock.getItemAmount(itemMock)).thenReturn(10);

        // Act
        quest.nextState(inventoryMock);

        // Assert
        assertEquals(0, quest.getAmountLeft()); // Deve ter consumido a necessidade
        // Como passámos um rewardMock, hasReward() deve ser true (dependendo da implementação de Quest)
        // Assumindo que hasReward() devolve true se reward != null:
        assertEquals(QuestState.CLAIM_REWARD, quest.getCurrentState());
    }

    @Test
    void testNextStateFromUnassignedWithPartialInventory() {
        /* Cenário: Apanhamos a quest, precisamos de 10, mas só temos 4.
           O amountLeft deve passar para 6 e o estado para IN_PROGRESS. */

        // Arrange
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.UNASSIGNED, itemMock, 10);

        // Temos 4 itens
        when(inventoryMock.getItemAmount(itemMock)).thenReturn(4);

        // Act
        quest.nextState(inventoryMock);

        // Assert
        assertEquals(6, quest.getAmountLeft()); // 10 - 4 = 6
        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
    }

    @Test
    void testNextStateFromUnassignedWithEmptyInventory() {
        // Arrange
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.UNASSIGNED, itemMock, 5);
        when(inventoryMock.getItemAmount(itemMock)).thenReturn(0);

        // Act
        quest.nextState(inventoryMock);

        // Assert
        assertEquals(5, quest.getAmountLeft()); // Não muda
        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
    }

    @Test
    void testNextStateFromInProgressToReward() {
        /* Cenário: A quest já está a decorrer. Chamamos nextState (provavelmente via interação).
           Deve avançar para CLAIM_REWARD se houver recompensa. */

        // Arrange
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, itemMock, 0);

        // Act
        quest.nextState(inventoryMock);

        // Assert
        assertEquals(QuestState.CLAIM_REWARD, quest.getCurrentState());
    }

    @Test
    void testNextStateFromInProgressToTalkToNPC() {
        /* Cenário: Igual ao de cima, mas SEM recompensa definida. */

        // Arrange (Reward é null)
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.IN_PROGRESS, null, itemMock, 0);

        // Act
        quest.nextState(inventoryMock);

        // Assert
        assertEquals(QuestState.TALK_TO_NPC, quest.getCurrentState());
    }

    @Test
    void testNextStateFromClaimToCompleted() {
        // Arrange
        FindQuest quest = new FindQuest(TITLE, DESC, QuestState.CLAIM_REWARD, rewardMock, itemMock, 0);

        // Act
        quest.nextState(inventoryMock);

        // Assert
        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
    }
}