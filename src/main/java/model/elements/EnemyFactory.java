package model.elements;

import model.strategies.FollowStrategy;
import model.strategies.MoveStrategy;
// Importar outras estratégias se existirem (ex: PatrolStrategy para o 'N')

public class EnemyFactory {

    public static Enemy createEnemy(char type, int x, int y) {
        switch (type) {
            case 'Z':
                return createZombie(x, y);
            /*case 'S':                            exemplo
                return createSniper(x, y);*/
            default:
                return null;
        }
    }

    public static Enemy createZombie(int x, int y) {
        Enemy enemy = new Enemy(x, y, 20, 1, new FollowStrategy(), 'C', 0.20);
        enemy.setSprite(new Sprite("Z", "#326627"));
        return enemy;
    }
}