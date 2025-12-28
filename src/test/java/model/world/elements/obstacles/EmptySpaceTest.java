package model.world.elements.obstacles;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class EmptySpaceTest {

    @Test
    void testConstructor() {

        int x = 7;
        int y = 14;


        EmptySpace emptySpace = new EmptySpace(x, y);


        Assertions.assertEquals(x, emptySpace.getPosition().getX(), "O X deve ser 7");
        Assertions.assertEquals(y, emptySpace.getPosition().getY(), "O Y deve ser 14");
    }

    @Test
    void testInheritance() {
        EmptySpace emptySpace = new EmptySpace(0, 0);


        Assertions.assertTrue(emptySpace instanceof Obstacle, "EmptySpace deve ser uma instância de Obstacle");
    }
}