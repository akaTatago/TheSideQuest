package controller.world;

import controller.Controller;
import game.Game;
import model.world.elements.Position;
import model.world.elements.enemy.Enemy;
import model.enums.Command;
import model.world.World;

public class EnemyController extends Controller<World> {
    private long lastMovement;

    public EnemyController(World world) {
        super(world);
    }

    @Override
    public void update(Game game, Command command) {
        long currentTime = System.currentTimeMillis();

        for (Enemy enemy : getModel().getCurrentRoom().getEnemies()) {
            if (enemy.canMove(currentTime)) {
                moveEnemy(enemy);
                enemy.setLastMovementTime(currentTime);
            }
        }
    }

    private void moveEnemy(Enemy enemy) {
        Position playerPos = getModel().getPlayer().getPosition();

        Position nextPos = enemy.getMoveStrategy().getNextMove(enemy.getPosition(), playerPos);

        if (nextPos.equals(playerPos)) {
            getModel().getPlayer().decreaseHealth(enemy.getDamage());

            int dx = playerPos.getX() - enemy.getPosition().getX();
            int dy = playerPos.getY() - enemy.getPosition().getY();
            Position knockbackPos = new Position(playerPos.getX() + dx, playerPos.getY() + dy);

            if (getModel().getCurrentRoom().isPositionFree(knockbackPos.getX(), knockbackPos.getY())) {
                getModel().getPlayer().setPosition(knockbackPos);
            }

            return;
        }

        if (getModel().getCurrentRoom().isPositionFree(nextPos.getX(), nextPos.getY())) {
            enemy.setPosition(nextPos);
        }

        enemy.updateColorByHealth();
    }
}