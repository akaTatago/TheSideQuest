package model.world.elements.enemy.strategies;

import model.world.elements.Position;

public class FollowStrategy implements MoveStrategy {
    @Override
    public Position getNextMove(Position currentPos, Position targetPos) {
        int dx = 0;
        int dy = 0;

        if (currentPos.getX() < targetPos.getX()) dx = 1;
        if (currentPos.getX() > targetPos.getX()) dx = -1;

        if (currentPos.getY() < targetPos.getY()) dy = 1;
        if (currentPos.getY() > targetPos.getY()) dy = -1;

        return new Position(currentPos.getX() + dx, currentPos.getY() + dy);
    }
}