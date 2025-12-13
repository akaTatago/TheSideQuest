package controller;

import model.Game;
import model.Position;
import model.elements.Enemy;
import model.enums.Command;
import model.world.World;

import java.io.IOException;

public class EnemyController extends Controller<World> {
    private long lastMovement;

    public EnemyController(World world) {
        super(world);
        this.lastMovement = 0;
    }

    @Override
    public void update(Game game, Command command) {
        long time = System.currentTimeMillis();
        if (time - lastMovement > 750) { //a cada 0.75s

            for (Enemy enemy : getModel().getCurrentRoom().getEnemies()) {
                moveEnemy(enemy);
            }

            lastMovement = time;
        }
    }

    private void moveEnemy(Enemy enemy) {
        Position playerPos = getModel().getPlayer().getPosition();

        Position nextPos = enemy.getMoveStrategy().getNextMove(enemy.getPosition(), playerPos);

        if (nextPos.equals(playerPos)) {
            getModel().getPlayer().decreaseHealth(enemy.getDamage());
            System.out.println("vida restante do player: " + getModel().getPlayer().getHealth());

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
    }
}