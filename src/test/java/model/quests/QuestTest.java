package model.quests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class QuestTest {

    @Mock
    private Reward rewardMock;

    private Quest quest;
    private final String TITLE = "A Grande Jornada";
    private final String DESC = "Vai até à montanha.";

    @BeforeEach
    void setUp() {
        // Inicialização padrão para a maioria dos testes
        quest = new Quest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock);
    }

    @Test
    void testConstructorsAndDefaults() {
        // 1. Testar construtor completo
        Quest q1 = new Quest(TITLE, DESC, QuestState.UNASSIGNED, rewardMock);
        assertEquals(QuestState.UNASSIGNED, q1.getCurrentState());
        assertTrue(q1.hasReward());

        // 2. Testar construtor sem Reward (deve ser null)
        Quest q2 = new Quest(TITLE, DESC, QuestState.IN_PROGRESS);
        assertNull(q2.getReward());
        assertFalse(q2.hasReward());

        // 3. Testar construtor mais simples (Default State: IN_PROGRESS, No Reward)
        Quest q3 = new Quest(TITLE, DESC);
        assertEquals(QuestState.IN_PROGRESS, q3.getCurrentState());
        assertNull(q3.getReward());
    }

    @Test
    void testGettersAndSetters() {
        quest.setTitle("Novo Título");
        assertEquals("Novo Título", quest.getTitle());

        quest.setDescription("Nova Descrição");
        assertEquals("Nova Descrição", quest.getDescription());

        quest.setOwnerName("NPC João");
        assertEquals("NPC João", quest.getOwnerName());

        quest.setReward(null);
        assertFalse(quest.hasReward());
    }

    // --- TESTES DE TRANSIÇÃO DE ESTADOS (nextState) ---

    @Test
    void testNextStateFromUnassigned() {
        // Arrange
        quest.setCurrentState(QuestState.UNASSIGNED);

        // Act
        quest.nextState();

        // Assert
        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
    }

    @Test
    void testNextStateFromInProgressWithReward() {
        // Arrange
        quest.setCurrentState(QuestState.IN_PROGRESS);
        quest.setReward(rewardMock); // Tem recompensa

        // Act
        quest.nextState();

        // Assert
        // Se tem recompensa, deve ir para CLAIM_REWARD
        assertEquals(QuestState.CLAIM_REWARD, quest.getCurrentState());
    }

    @Test
    void testNextStateFromInProgressWithoutReward() {
        // Arrange
        quest.setCurrentState(QuestState.IN_PROGRESS);
        quest.setReward(null); // NÃO tem recompensa

        // Act
        quest.nextState();

        // Assert
        // Se não tem recompensa, salta o CLAIM e vai para TALK_TO_NPC (ou direto, dependendo da lógica)
        // O teu código diz: else currentState = QuestState.TALK_TO_NPC;
        assertEquals(QuestState.TALK_TO_NPC, quest.getCurrentState());
    }

    @Test
    void testNextStateFromClaimReward() {
        // Arrange
        quest.setCurrentState(QuestState.CLAIM_REWARD);

        // Act
        quest.nextState();

        // Assert
        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
    }

    @Test
    void testNextStateFromTalkToNPC() {
        // Arrange
        quest.setCurrentState(QuestState.TALK_TO_NPC);

        // Act
        quest.nextState();

        // Assert
        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
    }

    @Test
    void testNextStateFromCompleted() {
        // Arrange
        quest.setCurrentState(QuestState.COMPLETED);

        // Act
        quest.nextState();

        // Assert
        // O código não tem if para COMPLETED, por isso deve manter-se COMPLETED (não faz nada)
        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
    }

    // --- TESTES DE EQUALS ---

    @Test
    void testEquals() {
        // 1. Igual a si mesmo
        assertEquals(quest, quest);

        // 2. Igual a outro objeto com mesmos dados
        Quest questClone = new Quest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock);
        assertEquals(quest, questClone);

        // 3. Diferente se o título mudar
        Quest questDiffTitle = new Quest("Outro Título", DESC, QuestState.IN_PROGRESS, rewardMock);
        assertNotEquals(quest, questDiffTitle);

        // 4. Diferente se o estado mudar
        Quest questDiffState = new Quest(TITLE, DESC, QuestState.COMPLETED, rewardMock);
        assertNotEquals(quest, questDiffState);

        // 5. Diferente de null e outros tipos
        assertNotEquals(quest, null);
        assertNotEquals(quest, "Uma String");
    }
}