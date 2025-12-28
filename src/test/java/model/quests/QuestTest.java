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

        quest = new Quest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock);
    }

    @Test
    void testConstructorsAndDefaults() {

        Quest q1 = new Quest(TITLE, DESC, QuestState.UNASSIGNED, rewardMock);
        assertEquals(QuestState.UNASSIGNED, q1.getCurrentState());
        assertTrue(q1.hasReward());


        Quest q2 = new Quest(TITLE, DESC, QuestState.IN_PROGRESS);
        assertNull(q2.getReward());
        assertFalse(q2.hasReward());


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



    @Test
    void testNextStateFromUnassigned() {

        quest.setCurrentState(QuestState.UNASSIGNED);

        quest.nextState();

        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
    }

    @Test
    void testNextStateFromInProgressWithReward() {

        quest.setCurrentState(QuestState.IN_PROGRESS);
        quest.setReward(rewardMock); // Tem recompensa

        quest.nextState();

        assertEquals(QuestState.CLAIM_REWARD, quest.getCurrentState());
    }

    @Test
    void testNextStateFromInProgressWithoutReward() {

        quest.setCurrentState(QuestState.IN_PROGRESS);
        quest.setReward(null);

        quest.nextState();

        assertEquals(QuestState.TALK_TO_NPC, quest.getCurrentState());
    }

    @Test
    void testNextStateFromClaimReward() {

        quest.setCurrentState(QuestState.CLAIM_REWARD);

        quest.nextState();

        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
    }

    @Test
    void testNextStateFromTalkToNPC() {

        quest.setCurrentState(QuestState.TALK_TO_NPC);

        quest.nextState();

        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
    }

    @Test
    void testNextStateFromCompleted() {

        quest.setCurrentState(QuestState.COMPLETED);

        quest.nextState();

        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
    }



    @Test
    void testEquals() {

        assertEquals(quest, quest);

        Quest questClone = new Quest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock);
        assertEquals(quest, questClone);

        Quest questDiffTitle = new Quest("Outro Título", DESC, QuestState.IN_PROGRESS, rewardMock);
        assertNotEquals(quest, questDiffTitle);

        Quest questDiffState = new Quest(TITLE, DESC, QuestState.COMPLETED, rewardMock);
        assertNotEquals(quest, questDiffState);

        assertNotEquals(quest, null);
        assertNotEquals(quest, "Uma String");
    }
}