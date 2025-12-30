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
    private final String TITLE = "THE Journey";
    private final String DESC = "Go to the mountain.";

    @BeforeEach
    void setUp() {
        quest = new Quest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock);
        quest.setOwnerName("Bob");
    }

    @Test
    void testConstructorsAndDefaults() {
        Quest q1 = new Quest(TITLE, DESC, QuestState.UNASSIGNED, rewardMock);
        assertEquals(QuestState.UNASSIGNED, q1.getCurrentState());
        assertEquals("Quest: The quest was not assigned yet.", q1.toString());
        assertTrue(q1.hasReward());

        Quest q2 = new Quest(TITLE, DESC, QuestState.IN_PROGRESS);
        assertNull(q2.getReward());
        assertFalse(q2.hasReward());

        Quest q3 = new Quest(TITLE, DESC, rewardMock);
        assertNotNull(q3.getReward());
        assertTrue(q3.hasReward());

        Quest q4 = new Quest(TITLE, DESC);
        assertEquals(QuestState.IN_PROGRESS, q4.getCurrentState());
        assertNull(q4.getReward());
    }

    @Test
    void testGettersAndSetters() {
        quest.setTitle("New Title");
        assertEquals("New Title", quest.getTitle());

        quest.setDescription("New description");
        assertEquals("New description", quest.getDescription());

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
        assertEquals("Quest: " + TITLE, quest.toString());
    }

    @Test
    void testNextStateFromInProgressWithReward() {

        quest.setCurrentState(QuestState.IN_PROGRESS);
        quest.setReward(rewardMock); // Has reward

        quest.nextState();

        assertEquals(QuestState.CLAIM_REWARD, quest.getCurrentState());
        assertEquals("Claim your reward with Bob!", quest.objective());
    }

    @Test
    void testNextStateFromInProgressWithoutReward() {

        quest.setCurrentState(QuestState.IN_PROGRESS);
        quest.setReward(null);

        quest.nextState();

        assertEquals(QuestState.TALK_TO_NPC, quest.getCurrentState());
        assertEquals("Go talk with Bob.", quest.objective());
    }

    @Test
    void testNextStateFromClaimReward() {

        quest.setCurrentState(QuestState.CLAIM_REWARD);

        quest.nextState();

        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
        assertEquals("The quest has been completed.", quest.objective());
    }

    @Test
    void testNextStateFromTalkToNPC() {

        quest.setCurrentState(QuestState.TALK_TO_NPC);

        quest.nextState();

        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
        assertEquals("The quest has been completed.", quest.objective());
    }

    @Test
    void testNextStateFromCompleted() {

        quest.setCurrentState(QuestState.COMPLETED);

        quest.nextState();

        assertEquals(QuestState.COMPLETED, quest.getCurrentState());
        assertEquals("The quest has been completed.", quest.objective());
    }



    @Test
    void testEquals() {
        assertTrue(quest.equals(quest));

        Quest questClone = new Quest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock);
        assertEquals(quest, questClone);

        Quest questDiffTitle = new Quest("Another title", DESC, QuestState.IN_PROGRESS, rewardMock);
        assertNotEquals(quest, questDiffTitle);

        Quest questDiffState = new Quest(TITLE, DESC, QuestState.COMPLETED, rewardMock);
        assertNotEquals(quest, questDiffState);

        assertNotEquals(null, quest);
        assertFalse(quest.equals(" "));
    }

    @Test
    void testObjective_DefaultCase() {
        Quest quest = new Quest("Find treasure", "desc", null, rewardMock);
        assertEquals("err?", quest.objective());
    }
}