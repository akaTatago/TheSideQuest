package controller;

import controller.Controller;
import model.Command;
import model.Game;
import model.Position;
import model.elements.PlayerCharacter;
import model.world.World;

public class PlayerCharacterController extends Controller<PlayerCharacter> {
    private World world;

    public PlayerCharacterController(PlayerCharacter player, World world) {
        super(player);
        this.world = world;
    }

    @Override
    public void update(Game game, Command command) {
        int dx = 0;
        int dy = 0;

        if (command == Command.UP) dy = -1;
        if (command == Command.DOWN) dy = 1;
        if (command == Command.LEFT) dx = -1;
        if (command == Command.RIGHT) dx = 1;

        if (dx != 0 || dy != 0) {
            movePlayer(dx, dy);
        }
    }

    private void movePlayer(int dx, int dy) {
        Position currentPos = getModel().getPosition();
        int nextX = currentPos.getX() + dx;
        int nextY = currentPos.getY() + dy;

        if (world.getCurrentRoom().isPositionFree(nextX, nextY)) {
            getModel().setPosition(new Position(nextX, nextY));
        }
    }
}