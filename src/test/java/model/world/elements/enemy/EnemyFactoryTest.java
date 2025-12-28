package model.world.elements.enemy;

import model.world.elements.enemy.strategies.FollowStrategy;
import model.world.elements.enemy.strategies.ScoutStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class EnemyFactoryTest {

    @Test
    void testCreateScoutEnemy() {
        int x = 10;
        int y = 15;

        Enemy enemy = EnemyFactory.createEnemy(EnemyType.SCOUT, x, y);


        Assertions.assertNotNull(enemy);
        Assertions.assertEquals(EnemyType.SCOUT, enemy.getEnemyType());
        Assertions.assertEquals(x, enemy.getPosition().getX());
        Assertions.assertEquals(y, enemy.getPosition().getY());


        Assertions.assertTrue(enemy.getMoveStrategy() instanceof ScoutStrategy,
                "O inimigo SCOUT deve ter a ScoutStrategy");


        Assertions.assertEquals(EnemyType.SCOUT.getSymbol(), enemy.getSprite().getSymbol());
    }

    @Test
    void testCreateZombieEnemy() {

        Enemy enemy = EnemyFactory.createEnemy(EnemyType.ZOMBIE, 5, 5);

        Assertions.assertNotNull(enemy);
        Assertions.assertEquals(EnemyType.ZOMBIE, enemy.getEnemyType());


        Assertions.assertTrue(enemy.getMoveStrategy() instanceof FollowStrategy,
                "O inimigo ZOMBIE deve ter a FollowStrategy");
    }

    @Test
    void testDefaultStrategy() {

        Enemy enemy = EnemyFactory.createEnemy(EnemyType.ZOMBIE, 0, 0);

        Assertions.assertTrue(enemy.getMoveStrategy() instanceof FollowStrategy);
    }
}