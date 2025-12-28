package model.world.elements.enemy.strategies;

import model.world.elements.Position;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RandomStrategyTest {

    private RandomStrategy strategy;

    @BeforeEach
    void setUp() {
        strategy = new RandomStrategy();
    }

    @Test
    void testGetNextMove_IsWithinBounds() {
        Position current = new Position(10, 10);
        Position target = new Position(0, 0); // O alvo é ignorado nesta estratégia

        // Vamos testar 100 movimentos para garantir que todos são válidos
        for (int i = 0; i < 100; i++) {
            Position next = strategy.getNextMove(current, target);

            int diffX = Math.abs(next.getX() - current.getX());
            int diffY = Math.abs(next.getY() - current.getY());

            // 1. O inimigo deve ter-se movido exatamente 1 quadrado (X ou Y)
            // A soma das diferenças deve ser 1 (ex: 1+0 ou 0+1)
            Assertions.assertEquals(1, diffX + diffY, "O movimento deve ser de exatamente 1 unidade");

            // 2. Não pode haver movimento diagonal (dx e dy não podem ser ambos 1 ou ambos 0)
            Assertions.assertTrue(diffX == 0 || diffY == 0, "O movimento não pode ser diagonal");
        }
    }

    @Test
    void testGetNextMove_CoversAllDirections() {
        Position current = new Position(10, 10);
        Position target = new Position(0, 0);

        boolean movedUp = false;
        boolean movedDown = false;
        boolean movedLeft = false;
        boolean movedRight = false;

        // Rodamos 200 vezes para ter uma probabilidade estatística quase certa de tocar em todas
        for (int i = 0; i < 200; i++) {
            Position next = strategy.getNextMove(current, target);
            if (next.getY() < current.getY()) movedUp = true;
            if (next.getY() > current.getY()) movedDown = true;
            if (next.getX() < current.getX()) movedLeft = true;
            if (next.getX() > current.getX()) movedRight = true;
        }

        Assertions.assertTrue(movedUp, "Deve ser capaz de mover para cima");
        Assertions.assertTrue(movedDown, "Deve ser capaz de mover para baixo");
        Assertions.assertTrue(movedLeft, "Deve ser capaz de mover para a esquerda");
        Assertions.assertTrue(movedRight, "Deve ser capaz de mover para a direita");
    }
}