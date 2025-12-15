package controller;

import model.elements.SwordAttack;
import model.elements.obstacles.EmptySpace;
import model.elements.obstacles.LockedDoor;
import model.elements.obstacles.Obstacle;
import model.enums.Command;
import model.Game;
import model.Position;
import model.elements.PlayerCharacter;
import model.enums.Direction;
import model.world.World;

public class PlayerCharacterController extends Controller<PlayerCharacter> {
    private World world;

    public PlayerCharacterController(PlayerCharacter player, World world) {
        super(player);
        this.world = world;
    }

    @Override
    public void update(Game game, Command command) {
        getModel().decreaseCooldown();

        if (command == Command.UP) getModel().setFacing(Direction.UP);
        if (command == Command.RIGHT) getModel().setFacing(Direction.RIGHT);
        if (command == Command.DOWN) getModel().setFacing(Direction.DOWN);
        if (command == Command.LEFT) getModel().setFacing(Direction.LEFT);

        if (command == Command.ATTACK) {
            if (getModel().canAttack() &&
                    (world.getCurrentAttack() == null || !world.getCurrentAttack().isActive())) {

                startAttack();
                getModel().setAttackCooldown(30);
            }
        }

        int dx = 0, dy = 0;
        if (command == Command.UP) dy = -1;
        if (command == Command.DOWN) dy = 1;
        if (command == Command.LEFT) dx = -1;
        if (command == Command.RIGHT) dx = 1;

        if (dx != 0 || dy != 0) movePlayer(dx, dy);
    }

    private void movePlayer(int dx, int dy) {
        Position currentPos = getModel().getPosition();
        int nextX = currentPos.getX() + dx;
        int nextY = currentPos.getY() + dy;

        Obstacle obstacle = world.getCurrentRoom().positionObstacle(nextX, nextY);

        boolean canMoveThrough = obstacle instanceof EmptySpace || (obstacle instanceof LockedDoor lockedDoor && lockedDoor.isOpen());

        if (canMoveThrough) {
            getModel().setPosition(new Position(nextX, nextY));
        } else if (obstacle instanceof LockedDoor lockedDoor) {
            // fixme add code to check the door key!
            lockedDoor.setOpened(true);
        }
    }

    private void startAttack() {
        Position pos = getModel().getPosition();
        int x = pos.getX();
        int y = pos.getY();

        switch (getModel().getFacing()) {
            case UP: y -= 1; break;
            case DOWN: y += 1; break;
            case LEFT: x -= 1; break;
            case RIGHT: x += 1; break;
        }

        world.setAttack(new SwordAttack(x, y));
    }
}