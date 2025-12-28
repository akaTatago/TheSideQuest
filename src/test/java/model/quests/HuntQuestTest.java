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
    private final String TITLE = "Caça";
    private final String DESC = "Mata monstros";

    @BeforeEach
    void setUp() {

        if (EnemyType.values().length > 0) {
            enemyTypeReal = EnemyType.values()[0];
        } else {

            enemyTypeReal = null;
        }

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
        EnemyType newType;

        if (allTypes.length > 1) {
            newType = allTypes[1];
        } else {
            newType = allTypes[0];
        }

        huntQuest.setEnemyType(newType);
        assertEquals(newType, huntQuest.getEnemyType());
    }

    @Test
    void testToString() {

        String expected = "5x " + enemyTypeReal.toString();

        assertEquals(expected, huntQuest.toString());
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
        assertNotEquals(QuestState.IN_PROGRESS, questOneLeft.getCurrentState());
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
        assertEquals(huntQuest, huntQuest);


        HuntQuest otherQuest = new HuntQuest(TITLE, DESC, QuestState.IN_PROGRESS, rewardMock, enemyTypeReal, 10);
        assertNotEquals(huntQuest, otherQuest);

        assertNotEquals(huntQuest, null);
        assertNotEquals(huntQuest, "String");
    }
}