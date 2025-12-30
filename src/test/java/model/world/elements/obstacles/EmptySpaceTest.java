package model.world.elements.obstacles;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class EmptySpaceTest {

    @Test
    void testConstructor() {

        int x = 7;
        int y = 14;


        EmptySpace emptySpace = new EmptySpace(x, y);


        Assertions.assertEquals(x, emptySpace.getPosition().getX(), "X must be 7");
        Assertions.assertEquals(y, emptySpace.getPosition().getY(), "Y must be 14");
    }

    @Test
    void testInheritance() {
        EmptySpace emptySpace = new EmptySpace(0, 0);


        Assertions.assertInstanceOf(Obstacle.class, emptySpace,
                "EmptySpace must be an instance of Obstacle");
    }
}