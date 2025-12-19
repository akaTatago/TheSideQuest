package controller;

import model.elements.Item;
import model.elements.NPC;
import model.quests.FindQuest;
import model.quests.Quest;
import model.saves.Save;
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

import java.util.List;

public class PlayerCharacterController extends Controller<PlayerCharacter> {
    private final World world;
    private Save save;

    public PlayerCharacterController(PlayerCharacter player, World world) {
        super(player);
        this.world = world;
    }

    @Override
    public void update(Game game, Command command) {
        getModel().decreaseCooldown();

        this.save = game.getSave();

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

        if (command == Command.INTERACT) {
            tryInteract();
        }
    }

    private void movePlayer(int dx, int dy) {
        Position currentPos = getModel().getPosition();
        int nextX = currentPos.getX() + dx;
        int nextY = currentPos.getY() + dy;
        Position newPos = new Position(nextX, nextY);

        Obstacle obstacle = world.getCurrentRoom().positionObstacle(nextX, nextY);

        boolean canMoveThrough = obstacle instanceof EmptySpace || (obstacle instanceof LockedDoor lockedDoor && lockedDoor.isOpen());

        if (canMoveThrough) {
            getModel().setPosition(newPos);
            pickUpItems(newPos);

            save.setPlayerPosition(newPos);
        } else if (obstacle instanceof LockedDoor lockedDoor) {
            // Check if player has the desired key in his inventory
            if (world.getPlayer().getInventory().hasItem(lockedDoor.getKey())) {
                // Open the door
                lockedDoor.setOpened(true);

                // Mark/Save this door as open in Save
                Position roomID = world.getCurrentRoom().getRoomID();
                save.addOpenedDoor(roomID.getX(), roomID.getY(), nextX, nextY);
            }
        }
    }

    private void pickUpItems(Position position) {
        List<Item> items = world.getCurrentRoom().getItems();

        for (int i = items.size() - 1; i >= 0; i--) {
            Item item = items.get(i);
            if (item.getPosition().equals(position)){
                getModel().getInventory().addItem(item, 1);
                items.remove(i);

                checkFindQuests(item);
                break;
            }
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

    private void tryInteract() {
        Position playerPos = getModel().getPosition();
        Position targetPos = new Position(playerPos.getX(), playerPos.getY());

        switch (getModel().getFacing()) {
            case UP: targetPos.setY(targetPos.getY() - 1); break;
            case DOWN: targetPos.setY(targetPos.getY() + 1); break;
            case LEFT: targetPos.setX(targetPos.getX() - 1); break;
            case RIGHT: targetPos.setX(targetPos.getX() + 1); break;
        }


        NPC npc = world.getCurrentRoom().getNPCAt(targetPos.getX(), targetPos.getY());

        if (npc != null) {
            npc.interact(getModel());
        }
    }

    private void checkFindQuests(Item item) {
        Quest quest = getModel().getActiveQuest();
        if(quest instanceof FindQuest findQuest) {
            if(findQuest.getItem().getName().equals(item.getName())) {
                findQuest.collectedItem();
            }
        }
    }
}