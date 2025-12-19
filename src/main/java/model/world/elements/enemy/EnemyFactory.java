package model.world.elements.enemy;

import model.world.elements.Sprite;
import model.world.elements.enemy.strategies.FollowStrategy;
import model.world.elements.enemy.strategies.MoveStrategy;
import model.world.elements.enemy.strategies.ScoutStrategy;

public class EnemyFactory {

    public static Enemy createEnemy(EnemyType type, int x, int y) {
        MoveStrategy strategy;

        switch (type) {
            case SCOUT:
                strategy = new ScoutStrategy();
                break;
            case ZOMBIE:
            default:
                strategy = new FollowStrategy();
                break;
        }

        return new Enemy(
                type,
                x,
                y,
                type.getHealth(),
                type.getDamage(),
                strategy,
                type.getDropItemCode(),
                type.getDropChance(),
                new Sprite(type.getSymbol(), type.getColor())
        );
    }
}