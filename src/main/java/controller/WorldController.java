package controller;

import model.elements.SwordAttack;
import model.enums.Command;
import model.Game;
import model.Position;
import model.world.World;

public class WorldController extends Controller<World> {
    private final PlayerCharacterController playerController;

    public WorldController(World world) {
        super(world);
        this.playerController = new PlayerCharacterController(world.getPlayer(), world);
    }

    @Override
    public void update(Game game, Command command) {
        if (command == Command.CLOSE_GAME) {
            game.setState(null);
            return;
        }

        playerController.update(game, command);

        // Gerir o tempo de vida do ataque
        SwordAttack attack = getModel().getCurrentAttack();
        if (attack != null) {
            attack.decreaseDuration();
            if (!attack.isActive()) {
                getModel().setAttack(null);
            }
        }

        checkRoomTransition();
    }

    private void checkRoomTransition() {
        World world = getModel();
        Position playerPos = world.getPlayer().getPosition();
        int roomWidth = world.getCurrentRoom().getWidth();
        int roomHeight = world.getCurrentRoom().getHeight();

        if (playerPos.getX() <= 0) {
            world.changeRoom(-1, 0);
            playerPos.setX(roomWidth - 2);
        }
        else if (playerPos.getX() >= roomWidth - 1) {
            world.changeRoom(1, 0);
            playerPos.setX(1);
        }
        else if (playerPos.getY() <= 0) {
            world.changeRoom(0, -1);
            playerPos.setY(roomHeight - 2);
        }
        else if (playerPos.getY() >= roomHeight - 1) {
            world.changeRoom(0, 1);
            playerPos.setY(1);
        }
    }
}