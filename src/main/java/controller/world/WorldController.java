package controller.world;

import controller.Controller;
import model.quests.FindQuest;
import model.world.elements.item.Item;
import model.world.elements.item.ItemFactory;
import model.world.elements.enemy.EnemyType;
import model.quests.HuntQuest;
import model.quests.Quest;
import model.saves.Save;
import model.world.elements.enemy.Enemy;
import model.world.elements.player.SwordAttack;
import model.enums.Command;
import game.Game;
import model.world.elements.Position;
import model.menus.saves.SaveBeforeClose;
import model.world.World;
import states.menus.GameOverState;
import states.menus.PauseMenuState;
import states.menus.QuestsLogState;
import states.menus.SeeingInventoryState;
import states.saves.SaveBeforeCloseState;

import java.util.List;

public class WorldController extends Controller<World> {
    private final PlayerCharacterController playerController;
    private final EnemyController enemyController;
    private Save save;

    public WorldController(World world) {
        super(world);
        this.playerController = new PlayerCharacterController(world.getPlayer(), world);
        this.enemyController = new EnemyController(world);
    }

    @Override
    public void update(Game game, Command command) {
        this.save = game.getSave();

        if (getModel().getPlayer().getInventory().isEmpty() && !save.getInventory().isEmpty())
            getModel().getPlayer().getInventory().setRawInventory(save.getInventory());
        save.setInventory(getModel().getPlayer().getInventory());

        save.setPlayerHealth(getModel().getPlayer().getHealth());

        Quest activeQuest = getModel().getPlayer().getActiveQuest();
        if (activeQuest != null) {
            Save.ActiveQuestData data = new Save.ActiveQuestData();
            data.title = activeQuest.getTitle();
            data.description = activeQuest.getDescription();
            data.state = activeQuest.getCurrentState().toString();
            data.ownerNPC = activeQuest.getOwnerName();

            if (activeQuest.hasReward()) {
                data.rewardItem = activeQuest.getReward().getItem().getName();
                data.rewardAmount = activeQuest.getReward().getAmount();
            }

            if (activeQuest instanceof HuntQuest hq) {
                data.type = "HuntQuest";
                data.target = hq.getEnemyType().toString();
                data.progress = hq.getAmountLeft();
            } else if (activeQuest instanceof FindQuest fq) {
                data.type = "FindQuest";
                data.target = fq.getItem().getName();
                data.progress = fq.getAmountLeft();
            }
            save.setActiveQuest(data);
        } else {
            save.setActiveQuest(null);
        }

        for (Quest q : getModel().getPlayer().getCompletedQuests()) {
            save.addCompletedQuest(q.getTitle());
        }

        changeState(game, command);
        playerController.update(game, command);
        enemyController.update(game, command);
        manageSwordAttack();
        checkRoomTransition();
    }

    public void changeState(Game game, Command command) {
        if(getModel().getPlayer().getHealth() == 0) {
            game.clearAndSetState(new GameOverState());
        }

        if (command == Command.CLOSE_GAME || command == Command.FORCE_CLOSE_GAME) {
            game.setState(new SaveBeforeCloseState(new SaveBeforeClose()));
        }

        if (command == Command.PAUSE) {
            game.setState(new PauseMenuState(getModel()));
        }

        if (command == Command.INVENTORY) {
            game.setState(new SeeingInventoryState(getModel(), playerController.getModel().getInventory()));
        }

        if(command == Command.QUESTS){
            game.setState(new QuestsLogState(getModel(), playerController.getModel().getActiveQuest(), playerController.getModel().getCompletedQuests()));
        }
    }
;
    private void manageSwordAttack() {
        SwordAttack attack = getModel().getCurrentAttack();

        if (attack != null) {
            attack.decreaseDuration();
            if (!attack.isActive()) {
                getModel().setAttack(null);
            } else {
                checkAttackHitEnemy(attack);
            }
        }
    }

    private void checkRoomTransition() {
        World world = getModel();
        Position playerPos = world.getPlayer().getPosition();
        int roomWidth = world.getCurrentRoom().getWidth();
        int roomHeight = world.getCurrentRoom().getHeight();

        if (playerPos.getX() <= 0) {
            world.changeRoom(-1, 0);
            playerPos.setX(roomWidth - 2);
            save.setRoomID(world.getCurrentRoom().getRoomID());
        }
        else if (playerPos.getX() >= roomWidth - 1) {
            world.changeRoom(1, 0);
            playerPos.setX(1);
            save.setRoomID(world.getCurrentRoom().getRoomID());
        }
        else if (playerPos.getY() <= 0) {
            world.changeRoom(0, -1);
            playerPos.setY(roomHeight - 2);
            save.setRoomID(world.getCurrentRoom().getRoomID());
        }
        else if (playerPos.getY() >= roomHeight - 1) {
            world.changeRoom(0, 1);
            playerPos.setY(1);
            save.setRoomID(world.getCurrentRoom().getRoomID());
        }
    }

    private void checkAttackHitEnemy(SwordAttack attack) {
        if (attack.hasHit()) {
            return;
        }

        List<Enemy> enemies = getModel().getCurrentRoom().getEnemies();
        List<Position> attackPositions = attack.getAffectedPositions();

        for (int i = enemies.size() - 1; i >= 0; i--) {
            Enemy enemy = enemies.get(i);

            if (attackPositions.contains(enemy.getPosition())) {

                enemy.decreaseHealth(attack.getDamage());

                int dx = enemy.getPosition().getX() - playerController.getModel().getPosition().getX();
                int dy = enemy.getPosition().getY() - playerController.getModel().getPosition().getY();

                if (dx != 0) dx = dx / Math.abs(dx);
                if (dy != 0) dy = dy / Math.abs(dy);

                Position knockbackPos = new Position(enemy.getPosition().getX() + dx, enemy.getPosition().getY() + dy);

                if (getModel().getCurrentRoom().isPositionFree(knockbackPos.getX(), knockbackPos.getY())) {
                    enemy.setPosition(knockbackPos);
                }

                if (enemy.getHealth() <= 0) {
                    Position roomID = getModel().getCurrentRoom().getRoomID();
                    String enemyID = roomID.getX() + "_" + roomID.getY() + "_" +
                            enemy.getSpawnPosition().getX() + "_" + enemy.getSpawnPosition().getY();

                    save.addDeadEnemy(enemyID);

                    drop(enemy);
                    enemies.remove(i);
                    checkHuntQuests(enemy);
                    continue;
                }

                attack.setHasHit(true);
                return;
            }
        }
    }

    private void drop(Enemy enemy){
        if(Math.random()< enemy.getDropChance()){
            Item item = ItemFactory.createItem(enemy.getDropItemCode(), enemy.getPosition().getX(), enemy.getPosition().getY());

            if (item != null) {
                getModel().getCurrentRoom().addItem(item);
            }
        }
    }

    private void checkHuntQuests(Enemy enemy) {
        EnemyType enemyType = enemy.getEnemyType();
        Quest quest = getModel().getPlayer().getActiveQuest();
        if (quest instanceof HuntQuest huntQuest) {
            if (huntQuest.getEnemyType() == enemyType) {
                huntQuest.killedEnemy();
            }
        }
    }
}