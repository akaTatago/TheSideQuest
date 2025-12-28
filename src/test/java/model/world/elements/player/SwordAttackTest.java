package model.world.elements.player;

import model.world.elements.Position;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

class SwordAttackTest {

    @Test
    void testInitialization() {
        // Arrange
        Position p1 = new Position(5, 5);
        Position p2 = new Position(6, 5); // O ataque da espada ocupa mais que um bloco
        List<Position> positions = Arrays.asList(p1, p2);

        // Act
        SwordAttack attack = new SwordAttack(positions);

        // Assert
        // 1. Verifica se a posição do Elemento (super) é a primeira da lista
        Assertions.assertEquals(5, attack.getPosition().getX());
        Assertions.assertEquals(5, attack.getPosition().getY());

        // 2. Verifica se guardou a lista completa de posições afetadas
        Assertions.assertEquals(positions, attack.getAffectedPositions());
        Assertions.assertEquals(2, attack.getAffectedPositions().size());

        // 3. Verifica valores padrão
        Assertions.assertEquals(5, attack.getDamage(), "O dano base deve ser 5");
        Assertions.assertFalse(attack.hasHit(), "O ataque não deve começar como 'já acertou'");
        Assertions.assertTrue(attack.isActive(), "O ataque deve começar ativo");
    }

    @Test
    void testDurationLifecycle() {
        // Arrange
        List<Position> positions = Arrays.asList(new Position(0, 0));
        SwordAttack attack = new SwordAttack(positions);

        // Act & Assert
        // A duração inicial é 20. Vamos diminuir 19 vezes.
        for (int i = 0; i < 19; i++) {
            attack.decreaseDuration();
            Assertions.assertTrue(attack.isActive(), "Ainda deve estar ativo após " + (i+1) + " ticks");
        }

        // Diminuir a 20ª vez (Duração chega a 0)
        attack.decreaseDuration();
        Assertions.assertFalse(attack.isActive(), "O ataque deve expirar após 20 ticks");
    }

    @Test
    void testHasHitLogic() {
        // Arrange
        SwordAttack attack = new SwordAttack(Arrays.asList(new Position(0, 0)));

        // Act
        attack.setHasHit(true);

        // Assert
        Assertions.assertTrue(attack.hasHit(), "A flag hasHit deve ser atualizada");
    }
}