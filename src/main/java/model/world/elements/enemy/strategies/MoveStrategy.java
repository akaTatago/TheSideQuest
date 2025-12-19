package model.world.elements.enemy.strategies;

import model.world.elements.Position;

public interface MoveStrategy {
    Position getNextMove(Position currentPos, Position targetPos);
}