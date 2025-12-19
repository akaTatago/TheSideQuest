package model.world.elements.enemy;

import model.world.elements.Sprite;
import model.world.elements.enemy.strategies.FollowStrategy;
// Importar outras estratégias se existirem (ex: PatrolStrategy para o 'N')

public class EnemyFactory {

    public static Enemy createEnemy(EnemyType type, int x, int y) {
        Enemy enemy = new Enemy(
                type,
                x,
                y,
                type.getHealth(),
                type.getDamage(),
                new FollowStrategy(),
                type.getDropItemCode(),
                type.getDropChance(),
                new Sprite(type.getSymbol(), type.getColor())
        );
        return enemy;
    }
}