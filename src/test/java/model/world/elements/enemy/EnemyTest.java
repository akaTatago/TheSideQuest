package model.world.elements.enemy;

import com.googlecode.lanterna.TextColor;
import model.world.elements.Sprite;
import model.world.elements.enemy.strategies.MoveStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class EnemyTest {

    private Enemy enemy;
    private MoveStrategy mockStrategy;
    private Sprite mockSprite;

    private final EnemyType REAL_ENEMY_TYPE = EnemyType.ZOMBIE;

    @BeforeEach
    void setUp() {
        mockStrategy = Mockito.mock(MoveStrategy.class);
        mockSprite = Mockito.mock(Sprite.class);

        enemy = new Enemy(REAL_ENEMY_TYPE, 5, 5, 20, 10, mockStrategy, 'X', 0.5, mockSprite);
    }

    @Test
    void testInitialization() {
        Assertions.assertEquals(5, enemy.getPosition().getX());
        Assertions.assertEquals(20, enemy.getHealth());
        Assertions.assertEquals(REAL_ENEMY_TYPE, enemy.getEnemyType());
        Assertions.assertEquals(mockStrategy, enemy.getMoveStrategy());
    }

    @Test
    void testHealth_DecreaseAndHeal() {
        enemy.decreaseHealth(5);
        Assertions.assertEquals(15, enemy.getHealth());

        enemy.heal(2);
        Assertions.assertEquals(17, enemy.getHealth());
    }

    @Test
    void testUpdateColor_HighHealth_Green() {
        reset(mockSprite);
        enemy.updateColorByHealth();

        ArgumentCaptor<TextColor> colorCaptor = ArgumentCaptor.forClass(TextColor.class);
        verify(mockSprite).setColor(colorCaptor.capture());


        TextColor expected = TextColor.Factory.fromString("#326627");
        Assertions.assertEquals(expected, colorCaptor.getValue());
    }

    @Test
    void testUpdateColor_MediumHealth_YellowGreen() {
        reset(mockSprite);
        enemy.decreaseHealth(6);
        enemy.updateColorByHealth();

        ArgumentCaptor<TextColor> colorCaptor = ArgumentCaptor.forClass(TextColor.class);
        verify(mockSprite).setColor(colorCaptor.capture());

        TextColor expected = TextColor.Factory.fromString("#859900");
        Assertions.assertEquals(expected, colorCaptor.getValue());
    }

    @Test
    void testUpdateColor_LowHealth_Yellow() {
        reset(mockSprite);
        enemy.decreaseHealth(12);
        enemy.updateColorByHealth();

        ArgumentCaptor<TextColor> colorCaptor = ArgumentCaptor.forClass(TextColor.class);
        verify(mockSprite).setColor(colorCaptor.capture());

        TextColor expected = TextColor.Factory.fromString("#B58900");
        Assertions.assertEquals(expected, colorCaptor.getValue());
    }

    @Test
    void testUpdateColor_CriticalHealth_Red() {
        reset(mockSprite);
        enemy.decreaseHealth(16);
        enemy.updateColorByHealth();

        ArgumentCaptor<TextColor> colorCaptor = ArgumentCaptor.forClass(TextColor.class);
        verify(mockSprite).setColor(colorCaptor.capture());

        TextColor expected = TextColor.Factory.fromString("#DC322F");
        Assertions.assertEquals(expected, colorCaptor.getValue());
    }

    @Test
    void testCanMove_True() {

        long moveDelay = REAL_ENEMY_TYPE.getMoveDelay();

        enemy.setLastMovementTime(1000);


        long futureTime = 1000 + moveDelay + 10;

        Assertions.assertTrue(enemy.canMove(futureTime), "Deve mover-se se passar o tempo do delay");
    }

    @Test
    void testCanMove_False() {
        long moveDelay = REAL_ENEMY_TYPE.getMoveDelay();

        enemy.setLastMovementTime(1000);

        long tooSoonTime = 1000 + moveDelay - 1;

        Assertions.assertFalse(enemy.canMove(tooSoonTime), "Não deve mover-se antes do delay");
    }
}