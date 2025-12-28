package model.world.elements.enemy.strategies;

import model.world.elements.Position;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FollowStrategyTest {

    private FollowStrategy strategy;

    @BeforeEach
    void setUp() {
        strategy = new FollowStrategy();
    }

    @Test
    void testGetNextMove_DiagonalDownRight() {

        Position current = new Position(10, 10);
        Position target = new Position(15, 15);

        Position next = strategy.getNextMove(current, target);


        Assertions.assertEquals(11, next.getX());
        Assertions.assertEquals(11, next.getY());
    }

    @Test
    void testGetNextMove_HorizontalLeft() {

        Position current = new Position(10, 10);
        Position target = new Position(5, 10);

        Position next = strategy.getNextMove(current, target);

        Assertions.assertEquals(9, next.getX());
        Assertions.assertEquals(10, next.getY());
    }

    @Test
    void testGetNextMove_VerticalUp() {

        Position current = new Position(10, 10);
        Position target = new Position(10, 5);

        Position next = strategy.getNextMove(current, target);

        Assertions.assertEquals(10, next.getX());
        Assertions.assertEquals(9, next.getY());
    }

    @Test
    void testGetNextMove_AlreadyOnTarget() {

        Position current = new Position(10, 10);
        Position target = new Position(10, 10);

        Position next = strategy.getNextMove(current, target);


        Assertions.assertEquals(10, next.getX());
        Assertions.assertEquals(10, next.getY());
    }
}