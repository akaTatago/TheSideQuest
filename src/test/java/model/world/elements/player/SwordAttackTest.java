package model.world.elements.player;

import model.world.elements.Position;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

class SwordAttackTest {

    @Test
    void testInitialization() {

        Position p1 = new Position(5, 5);
        Position p2 = new Position(6, 5);
        List<Position> positions = Arrays.asList(p1, p2);


        SwordAttack attack = new SwordAttack(positions);

        Assertions.assertEquals(5, attack.getPosition().getX());
        Assertions.assertEquals(5, attack.getPosition().getY());

        Assertions.assertEquals(positions, attack.getAffectedPositions());
        Assertions.assertEquals(2, attack.getAffectedPositions().size());

        Assertions.assertEquals(5, attack.getDamage(), "O dano base deve ser 5");
        Assertions.assertFalse(attack.hasHit(), "O ataque não deve começar como 'já acertou'");
        Assertions.assertTrue(attack.isActive(), "O ataque deve começar ativo");
    }

    @Test
    void testDurationLifecycle() {

        List<Position> positions = Arrays.asList(new Position(0, 0));
        SwordAttack attack = new SwordAttack(positions);


        for (int i = 0; i < 19; i++) {
            attack.decreaseDuration();
            Assertions.assertTrue(attack.isActive(), "Ainda deve estar ativo após " + (i+1) + " ticks");
        }


        attack.decreaseDuration();
        Assertions.assertFalse(attack.isActive(), "O ataque deve expirar após 20 ticks");
    }

    @Test
    void testHasHitLogic() {

        SwordAttack attack = new SwordAttack(Arrays.asList(new Position(0, 0)));

        attack.setHasHit(true);

        Assertions.assertTrue(attack.hasHit(), "A flag hasHit deve ser atualizada");
    }
}