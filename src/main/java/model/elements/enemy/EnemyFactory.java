package model.elements.enemy;

import model.elements.Sprite;
import model.strategies.FollowStrategy;
// Importar outras estratégias se existirem (ex: PatrolStrategy para o 'N')

public class EnemyFactory {

    public static Enemy createEnemy(EnemyType type, int x, int y) {
        switch (type) {
            case EnemyType.ZOMBIE:
                return createZombie(x, y);
            /*case EnemyType.SNIPER:                            exemplo
                return createSniper(x, y);*/
            default:
                return null;
        }
    }

    public static Enemy createZombie(int x, int y) {
        Enemy enemy = new Enemy(x, y, 20, 1, new FollowStrategy(), 'C', 0.20);
        enemy.setSprite(new Sprite(EnemyType.ZOMBIE.getSymbol(), "#326627"));
        return enemy;
    }
}