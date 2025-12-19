package model.world.elements.enemy.strategies;

import model.world.elements.Position;

public class ScoutStrategy implements MoveStrategy {
    private MoveStrategy currentStrategy;

    public ScoutStrategy() {
        this.currentStrategy = new RandomStrategy();
    }

    @Override
    public Position getNextMove(Position currentPos, Position targetPos) {

        if (currentStrategy instanceof RandomStrategy) {

            int xDiff = Math.abs(currentPos.getX() - targetPos.getX());
            int yDiff = Math.abs(currentPos.getY() - targetPos.getY());

            if (xDiff <= 2 && yDiff <= 2) {
                this.currentStrategy = new FollowStrategy();
            }
        }

        return currentStrategy.getNextMove(currentPos, targetPos);
    }
}