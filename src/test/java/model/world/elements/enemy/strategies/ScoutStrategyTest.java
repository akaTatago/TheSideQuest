package model.world.elements.enemy.strategies;

import model.world.elements.Position;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ScoutStrategyTest {

    private ScoutStrategy scoutStrategy;

    @BeforeEach
    void setUp() {
        scoutStrategy = new ScoutStrategy();
    }

    @Test
    void testInitialState_IsRandom() {
        Position current = new Position(10, 10);
        Position farTarget = new Position(30, 30); // Muito longe (> 5)

        // No modo Random, o inimigo move-se apenas 1 casa (X ou Y)
        // e não necessariamente em direção ao alvo.
        Position next = scoutStrategy.getNextMove(current, farTarget);

        int diff = Math.abs(next.getX() - current.getX()) + Math.abs(next.getY() - current.getY());
        Assertions.assertEquals(1, diff, "Inicialmente deve comportar-se como Random (move 1 casa)");
    }

    @Test
    void testTransition_ToFollowStrategy() {
        Position current = new Position(10, 10);
        Position nearTarget = new Position(12, 12); // Distância = 2 (dentro do limite de 5)

        // 1. O primeiro movimento dentro do range deve ativar o FollowStrategy
        // O FollowStrategy para (10,10) -> (12,12) resultará em (11,11)
        Position next = scoutStrategy.getNextMove(current, nearTarget);

        Assertions.assertEquals(11, next.getX());
        Assertions.assertEquals(11, next.getY());
    }

    @Test
    void testPersistentFollow_AfterLeavingRange() {
        Position current = new Position(10, 10);
        Position nearTarget = new Position(12, 12);

        // Ativa o modo Follow
        scoutStrategy.getNextMove(current, nearTarget);

        // Agora o alvo afasta-se para longe (ex: 50, 50)
        Position farTarget = new Position(50, 50);
        Position next = scoutStrategy.getNextMove(current, farTarget);

        // Se o estado for persistente, ele continuará a perseguir (11,11)
        // em vez de voltar a andar aleatoriamente.
        Assertions.assertEquals(11, next.getX(), "Deve continuar em modo Follow mesmo se o alvo se afastar");
        Assertions.assertEquals(11, next.getY());
    }

    @Test
    void testEdgeOfRange() {
        Position current = new Position(10, 10);
        // Exatamente no limite de 5 blocos (10+5, 10+5)
        Position edgeTarget = new Position(15, 15);

        Position next = scoutStrategy.getNextMove(current, edgeTarget);

        // Deve ativar Follow e mover para (11,11)
        Assertions.assertEquals(11, next.getX());
        Assertions.assertEquals(11, next.getY());
    }
}