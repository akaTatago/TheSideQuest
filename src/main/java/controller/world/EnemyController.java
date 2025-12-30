package controller.world;

import controller.Controller;
import game.Game;
import model.world.elements.Position;
import model.world.elements.enemy.Enemy;
import model.enums.Command;
import model.world.World;

public class EnemyController extends Controller<World> {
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
            int dx = nextPos.getX() - enemy.getPosition().getX();
            int dy = nextPos.getY() - enemy.getPosition().getY();

            // block diagonal movement if it's trying to move through an 'empty' corner
            if (Math.abs(dx) == 1 && Math.abs(dy) == 1) {
                boolean freeX = getModel().getCurrentRoom()
                        .isPositionFree(enemy.getPosition().getX() + dx, enemy.getPosition().getY());
                boolean freeY = getModel().getCurrentRoom()
                        .isPositionFree(enemy.getPosition().getX(), enemy.getPosition().getY() + dy);

                // Using && only blocks movement when both sides are blocked, allowing corner-cutting.
                // Using || would block diagonal movement if at least one adjacent side is blocked.
                if (!freeX && !freeY) {
                    return;
                }
            }

            enemy.setPosition(nextPos);
        }

        enemy.updateColorByHealth();
    }
}