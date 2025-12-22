package controller.world;

import controller.Controller;
import model.quests.QuestState;
import model.world.elements.item.Item;
import model.world.elements.npc.NPC;
import model.quests.FindQuest;
import model.quests.Quest;
import model.saves.Save;
import model.world.elements.obstacles.*;
import model.world.elements.player.SwordAttack;
import model.enums.Command;
import game.Game;
import model.world.elements.Position;
import model.world.elements.player.PlayerCharacter;
import model.enums.Direction;
import model.world.World;
import model.world.Room;

import java.util.ArrayList;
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

                Position roomID = world.getCurrentRoom().getRoomID();
                String itemID = roomID.getX() + "_" + roomID.getY() + "_" +
                        item.getPosition().getX() + "_" + item.getPosition().getY() + "_" + item.getName();
                save.addCollectedItem(itemID);

                checkFindQuests(item);
                break;
            }
        }
    }

    private void startAttack() {
        int range = 1;

        if (getModel().getInventory().hasItem(new Item("long sword"))) {
            range = 2;
        }

        List<Position> attackPositions = calculateAttackPositions(getModel().getPosition(), getModel().getFacing(), range);

        if (!attackPositions.isEmpty()) {
            world.setAttack(new SwordAttack(attackPositions));
        }
    }

    private List<Position> calculateAttackPositions(Position startPos, Direction direction, int range) {
        List<Position> positions = new ArrayList<>();

        for (int i = 1; i <= range; i++) {
            int x = startPos.getX();
            int y = startPos.getY();

            switch (direction) {
                case UP:    y -= i; break;
                case DOWN:  y += i; break;
                case LEFT:  x -= i; break;
                case RIGHT: x += i; break;
            }

            Position targetPos = new Position(x, y);

            if(isAttackBlocked(world.getCurrentRoom(), targetPos)){
                break;
            }

            positions.add(targetPos);
        }
        return positions;
    }

    private boolean isAttackBlocked(Room room, Position pos) {
        for(Wall wall : room.getWalls()) {
            if(wall.getPosition().equals(pos)) {
                return true;
            }
        }

        for(Water water : room.getWaters()) {
            if(water.getPosition().equals(pos)) {
                return true;
            }
        }

        for(LockedDoor ld : room.getLockedDoors()) {
            if(ld.getPosition().equals(pos)) {
                return true;
            }
        }

        //FAZER O MESMO PARA OUTROS OBSTACULOS

        return false;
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

            if (npc.hasQuest()) {
                Quest quest = npc.getQuest();
                save.updateNpcState(npc.getName(), quest.getCurrentState());

                if (quest.getCurrentState() == QuestState.COMPLETED) {
                    if (!getModel().getCompletedQuests().contains(quest)) {
                        getModel().getCompletedQuests().add(quest);
                    }
                }
            }
        }
    }

    private void checkFindQuests(Item item) {
        Quest quest = getModel().getActiveQuest();
        if(quest instanceof FindQuest findQuest) {

            if(findQuest.getItem().getName().equals(item.getName())) {
                findQuest.collectedItem();
                save.updateNpcState(quest.getOwnerName(), quest.getCurrentState());
            }
        }
    }
}