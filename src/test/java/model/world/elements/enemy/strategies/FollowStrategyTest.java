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
        // Alvo está abaixo e à direita (10,10) -> (15,15)
        Position current = new Position(10, 10);
        Position target = new Position(15, 15);

        Position next = strategy.getNextMove(current, target);

        // Deve mover-se uma unidade em x e uma em y
        Assertions.assertEquals(11, next.getX());
        Assertions.assertEquals(11, next.getY());
    }

    @Test
    void testGetNextMove_HorizontalLeft() {
        // Alvo está apenas à esquerda (10,10) -> (5,10)
        Position current = new Position(10, 10);
        Position target = new Position(5, 10);

        Position next = strategy.getNextMove(current, target);

        Assertions.assertEquals(9, next.getX());
        Assertions.assertEquals(10, next.getY()); // Y mantém-se
    }

    @Test
    void testGetNextMove_VerticalUp() {
        // Alvo está apenas acima (10,10) -> (10,5)
        Position current = new Position(10, 10);
        Position target = new Position(10, 5);

        Position next = strategy.getNextMove(current, target);

        Assertions.assertEquals(10, next.getX()); // X mantém-se
        Assertions.assertEquals(9, next.getY());
    }

    @Test
    void testGetNextMove_AlreadyOnTarget() {
        // Já está na posição do alvo
        Position current = new Position(10, 10);
        Position target = new Position(10, 10);

        Position next = strategy.getNextMove(current, target);

        // Não se deve mover
        Assertions.assertEquals(10, next.getX());
        Assertions.assertEquals(10, next.getY());
    }
}