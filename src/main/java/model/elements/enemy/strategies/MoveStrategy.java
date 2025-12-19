package model.elements.enemy.strategies;

import model.elements.Position;

public interface MoveStrategy {
    Position getNextMove(Position currentPos, Position targetPos);
}