package model.world.elements.obstacles;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class HoleTest {

    @Test
    void testHoleConstructorAndSprite() {

        int x = 5;
        int y = 8;


        Hole hole = new Hole(x, y);


        Assertions.assertEquals(x, hole.getPosition().getX());
        Assertions.assertEquals(y, hole.getPosition().getY());


        Assertions.assertNotNull(hole.getSprite(), "O Hole deve ter um sprite");
        Assertions.assertEquals("█", hole.getSprite().getSymbol());


        TextColor expectedColor = TextColor.Factory.fromString("#000000");


        Assertions.assertEquals(expectedColor, hole.getSprite().getColor(),
                "A cor deve ser preto (#000000)");
    }
}