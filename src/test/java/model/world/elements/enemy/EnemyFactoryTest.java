package model.world.elements.enemy;

import model.world.elements.enemy.strategies.FollowStrategy;
import model.world.elements.enemy.strategies.ScoutStrategy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class EnemyFactoryTest {

    @Test
    void testCreateScoutEnemy() {
        // Arrange
        int x = 10;
        int y = 15;

        // Act
        Enemy enemy = EnemyFactory.createEnemy(EnemyType.SCOUT, x, y);

        // Assert
        Assertions.assertNotNull(enemy);
        Assertions.assertEquals(EnemyType.SCOUT, enemy.getEnemyType());
        Assertions.assertEquals(x, enemy.getPosition().getX());
        Assertions.assertEquals(y, enemy.getPosition().getY());

        // Verifica se o Scout recebeu a ScoutStrategy
        Assertions.assertTrue(enemy.getMoveStrategy() instanceof ScoutStrategy,
                "O inimigo SCOUT deve ter a ScoutStrategy");

        // Verifica se o Sprite foi criado com o símbolo do Enum
        Assertions.assertEquals(EnemyType.SCOUT.getSymbol(), enemy.getSprite().getSymbol());
    }

    @Test
    void testCreateZombieEnemy() {
        // Act
        Enemy enemy = EnemyFactory.createEnemy(EnemyType.ZOMBIE, 5, 5);

        // Assert
        Assertions.assertNotNull(enemy);
        Assertions.assertEquals(EnemyType.ZOMBIE, enemy.getEnemyType());

        // Verifica se o Zombie recebeu a FollowStrategy
        Assertions.assertTrue(enemy.getMoveStrategy() instanceof FollowStrategy,
                "O inimigo ZOMBIE deve ter a FollowStrategy");
    }

    @Test
    void testDefaultStrategy() {
        // O código da fábrica usa FollowStrategy como default para tipos não listados no switch
        // Se passares o Zombie, ele deve cair no default/zombie case
        Enemy enemy = EnemyFactory.createEnemy(EnemyType.ZOMBIE, 0, 0);

        Assertions.assertTrue(enemy.getMoveStrategy() instanceof FollowStrategy);
    }
}