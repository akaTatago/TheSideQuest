package model.world.elements.enemy.strategies;

import model.world.elements.Position;
import java.util.Random;

public class RandomStrategy implements MoveStrategy {
    private final Random random = new Random();

    @Override
    public Position getNextMove(Position currentPos, Position targetPos) {
        int direction = random.nextInt(4);
        int dx = 0, dy = 0;

        switch (direction) {
            case 0: dy = -1; break;
            case 1: dy = 1; break;
            case 2: dx = -1; break;
            case 3: dx = 1; break;
        }

        return new Position(currentPos.getX() + dx, currentPos.getY() + dy);
    }
}