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
        Position farTarget = new Position(30, 30);
        Position next = scoutStrategy.getNextMove(current, farTarget);

        int diff = Math.abs(next.getX() - current.getX()) + Math.abs(next.getY() - current.getY());
        Assertions.assertEquals(1, diff, "Strategy is initially Random && moves 1 space at a time");
    }

    @Test
    void testTransition_ToFollowStrategy() {
        Position current = new Position(10, 10);
        Position nearTarget = new Position(12, 12);


        Position next = scoutStrategy.getNextMove(current, nearTarget);

        Assertions.assertEquals(11, next.getX());
        Assertions.assertEquals(11, next.getY());
    }

    @Test
    void testPersistentFollow_AfterLeavingRange() {
        Position current = new Position(10, 10);
        Position nearTarget = new Position(12, 12);

        scoutStrategy.getNextMove(current, nearTarget);

        Position farTarget = new Position(50, 50);
        Position next = scoutStrategy.getNextMove(current, farTarget);


        Assertions.assertEquals(11, next.getX(), "Must continue to follow its target, even after it has moved far away");
        Assertions.assertEquals(11, next.getY());
    }

    @Test
    void testEdgeOfRange() {
        Position current = new Position(10, 10);

        Position edgeTarget = new Position(15, 15);

        Position next = scoutStrategy.getNextMove(current, edgeTarget);

        Assertions.assertEquals(11, next.getX());
        Assertions.assertEquals(11, next.getY());
    }
}