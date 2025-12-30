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
        Position target = new Position(0, 0);


        for (int i = 0; i < 100; i++) {
            Position next = strategy.getNextMove(current, target);

            int diffX = Math.abs(next.getX() - current.getX());
            int diffY = Math.abs(next.getY() - current.getY());

            Assertions.assertEquals(1, diffX + diffY, "Movement must have a 'value' of 1");

            Assertions.assertTrue(diffX == 0 || diffY == 0, "Movement cannot be diagonal, either horizontal or vertical.");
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


        for (int i = 0; i < 200; i++) {
            Position next = strategy.getNextMove(current, target);
            if (next.getY() < current.getY()) movedUp = true;
            if (next.getY() > current.getY()) movedDown = true;
            if (next.getX() < current.getX()) movedLeft = true;
            if (next.getX() > current.getX()) movedRight = true;
        }

        Assertions.assertTrue(movedUp, "Must be able to move UP");
        Assertions.assertTrue(movedDown, "Must be able to move DOWN");
        Assertions.assertTrue(movedLeft, "Must be able to move LEFT");
        Assertions.assertTrue(movedRight, "Must be able to move RIGHT");
    }
}