package model.quests;

import model.world.elements.enemy.EnemyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class HuntQuestTest {

    private EnemyType enemyTypeReal;

    @Mock
    private Reward rewardMock;

    private HuntQuest huntQuest;
    private final String TITLE = "Hunt";
    private final String DESC = "Kill monsters";

    @BeforeEach
    void setUp() {
        enemyTypeReal = EnemyType.values().length > 0 ? EnemyType.values()[0] : null;
        huntQuest = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, enemyTypeReal, 5);
    }

    @Test
    void testConstructorsAndGetters() {
        assertEquals(enemyTypeReal, huntQuest.getEnemyType());
        assertEquals(5, huntQuest.getAmountLeft());
        assertEquals(QuestState.IN_PROGRESS, huntQuest.getCurrentState());
    }

    @Test
    void testSetters() {
        huntQuest.setNumber(10);
        assertEquals(10, huntQuest.getAmountLeft());

        EnemyType[] allTypes = EnemyType.values();
        EnemyType newType = allTypes.length > 1 ? allTypes[1] : allTypes[0];

        huntQuest.setEnemyType(newType);
        assertEquals(newType, huntQuest.getEnemyType());
    }

    @Test
    void testToStringAndObjective() {
        assertEquals("HuntQuest: Kill 5 " + enemyTypeReal + "S.", huntQuest.toString());
        assertEquals("5x " + enemyTypeReal + "S", huntQuest.objective());

        HuntQuest singleQuest = new HuntQuest(TITLE, DESC, enemyTypeReal, 1);
        assertEquals("HuntQuest: Kill 1 " + enemyTypeReal + ".", singleQuest.toString());
        assertEquals("1x " + enemyTypeReal, singleQuest.objective());
    }

    @Test
    void testKilledEnemyDecrementsCounter() {
        huntQuest.killedEnemy();
        assertEquals(4, huntQuest.getAmountLeft());
        assertEquals(QuestState.IN_PROGRESS, huntQuest.getCurrentState());
    }

    @Test
    void testKilledEnemyCompletesQuest() {
        HuntQuest questOneLeft = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, enemyTypeReal, 1);

        questOneLeft.killedEnemy();

        assertEquals(0, questOneLeft.getAmountLeft());
        assertEquals(QuestState.CLAIM_REWARD, questOneLeft.getCurrentState());
    }

    @Test
    void testKilledEnemyIgnoredIfInactive() {
        HuntQuest questUnassigned = new HuntQuest(TITLE, DESC, QuestState.UNASSIGNED, enemyTypeReal, 5);
        questUnassigned.killedEnemy();
        assertEquals(5, questUnassigned.getAmountLeft());

        HuntQuest questCompleted = new HuntQuest(TITLE, DESC, QuestState.COMPLETED, enemyTypeReal, 0);
        questCompleted.killedEnemy();
        assertEquals(0, questCompleted.getAmountLeft());
    }

    @Test
    void testEquals() {
        assertFalse(huntQuest.equals(null));

        assertFalse(huntQuest.equals("string"));

        HuntQuest differentNumber = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, enemyTypeReal, 10);
        assertFalse(huntQuest.equals(differentNumber));

        HuntQuest differentType = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, EnemyType.values()[EnemyType.values().length - 1], 5);
        assertFalse(huntQuest.equals(differentType));

        HuntQuest identical = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, enemyTypeReal, 5);
        assertTrue(huntQuest.equals(identical));

        assertTrue(huntQuest.equals(huntQuest));
    }

    @Test
    void testToStringWhenNumberZero() {
        HuntQuest zeroQuest = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, enemyTypeReal, 0);
        assertEquals("HuntQuest: " + TITLE, zeroQuest.toString());
    }

    @Test
    void testObjectiveWithSingleAndMultipleEnemies() {
        HuntQuest single = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, enemyTypeReal, 1);
        assertEquals("1x " + enemyTypeReal, single.objective());

        HuntQuest multiple = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, enemyTypeReal, 5);
        assertEquals("5x " + enemyTypeReal + "S", multiple.objective());
    }

    @Test
    void testKilledEnemyBoundaryCases() {
        HuntQuest inactiveQuest = new HuntQuest(TITLE, DESC, QuestState.UNASSIGNED, enemyTypeReal, 3);
        inactiveQuest.killedEnemy();
        assertEquals(3, inactiveQuest.getAmountLeft());

        HuntQuest lastEnemy = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, enemyTypeReal, 1);
        lastEnemy.killedEnemy();
        assertEquals(0, lastEnemy.getAmountLeft());
        assertEquals(QuestState.TALK_TO_NPC, lastEnemy.getCurrentState());
    }

    @Test
    void testOtherConstructors() {
        EnemyType enemy = EnemyType.ZOMBIE;

        HuntQuest quest1 = new HuntQuest("Title", "Desc", QuestState.IN_PROGRESS, null, enemy, 3);
        assertNull(quest1.getReward());
        assertEquals(3, quest1.getAmountLeft());
        assertEquals(enemy, quest1.getEnemyType());

        HuntQuest quest2 = new HuntQuest("Title", "Desc", enemy);
        assertNull(quest2.getReward());
        assertEquals(1, quest2.getAmountLeft());
        assertEquals(enemy, quest2.getEnemyType());

        HuntQuest quest3 = new HuntQuest("Title", "Desc", enemy, 5);
        assertNull(quest3.getReward());
        assertEquals(5, quest3.getAmountLeft());
        assertEquals(enemy, quest3.getEnemyType());

        HuntQuest quest4 = new HuntQuest("Title", "Desc", rewardMock, enemy, 3);
        assertEquals(quest4.getReward(), rewardMock);
        assertEquals(3, quest4.getAmountLeft());
        assertEquals(enemy, quest4.getEnemyType());

        HuntQuest quest5 = new HuntQuest("Title", "Desc", rewardMock, enemy);
        assertEquals(quest5.getReward(), rewardMock);
        assertEquals(1, quest5.getAmountLeft());
        assertEquals(enemy, quest5.getEnemyType());
    }

    @Test
    void testEqualsCallsSuper() {
        EnemyType enemy = EnemyType.values()[0];
        HuntQuest baseQuest = new HuntQuest("Title", "Desc", QuestState.IN_PROGRESS, null, enemy, 3);

        HuntQuest differentTitleQuest = new HuntQuest("Other", "Desc", QuestState.IN_PROGRESS, null, enemy, 3);

        assertFalse(baseQuest.equals(differentTitleQuest));
    }

}