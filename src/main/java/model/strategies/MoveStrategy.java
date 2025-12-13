package model.strategies;

import model.Position;

public interface MoveStrategy {
    Position getNextMove(Position currentPos, Position targetPos);
}