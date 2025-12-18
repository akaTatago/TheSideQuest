package model.quests;

import model.elements.enemy.Enemy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HuntQuestTest {
    private HuntQuest quest;
    private Enemy enemy; //fixme use mock instead?

    @BeforeEach
    void setup() {
        enemy = new Enemy(0, 0, "JOKER");
        quest = new HuntQuest("Kill the target", 1, 0, enemy);
    }

    @Test
    void testConstructorInitializesDescription() {
        assertEquals("Kill the target", quest.getDescription());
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
    void testConstructorInitializesEnemy() {
        assertEquals(enemy, quest.getEnemy());
    }

    @Test
    void testSetEnemy() {
        Enemy newTarget = new Enemy(0, 0, "insomnias");
        quest.setEnemy(newTarget);

        assertEquals(newTarget, quest.getEnemy());
    }
}
