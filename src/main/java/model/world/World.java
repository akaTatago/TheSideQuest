package model.world;

import model.quests.*;
import model.world.elements.Position;
import model.world.elements.enemy.EnemyType;
import model.world.elements.item.Item;
import model.world.parsers.RoomParser;
import model.world.parsers.NPCParser;
import model.saves.Save;
import model.world.elements.player.PlayerCharacter;
import model.world.elements.player.SwordAttack;

import java.io.IOException;
import java.util.List;

public class World {
    private Room[][] rooms;
    private int width;
    private int height;
    private int roomWidth;
    private int roomHeight;
    private int currentRoomX;
    private int currentRoomY;
    private PlayerCharacter player;
    private SwordAttack currentAttack;
    private Save save;

    public World(int width, int height, int roomWidth, int roomHeight, Save save) {
        this.width = width;
        this.height = height;
        this.rooms = new Room[width][height];

        this.roomWidth = roomWidth;
        this.roomHeight = roomHeight-8;

        this.save = save;

        Position startingPos = new Position(roomWidth / 2, roomHeight / 2);
        if (!save.isEmpty())
            startingPos = this.save.getPlayerPosition();

        this.player = new PlayerCharacter(startingPos.getX(), startingPos.getY());

        if (!save.isEmpty()) {
            this.player.decreaseHealth(this.player.getHealth());
            this.player.heal(save.getPlayerHealth());
        }

        this.currentAttack = null;

        if (save.hasActiveQuest()) {
            Save.ActiveQuestData data = save.getActiveQuest();
            Quest quest = null;
            QuestState state = QuestState.valueOf(data.state);
            Reward reward = null;

            if (data.rewardItem != null) {
                reward = new Reward(new Item(data.rewardItem), data.rewardAmount);
            }

            if (data.type.equals("HuntQuest")) {
                EnemyType eType = EnemyType.valueOf(data.target);
                quest = new HuntQuest(data.title, data.description, state, reward, eType, data.progress);
            } else if (data.type.equals("FindQuest")) {
                Item item = new Item(data.target);
                quest = new FindQuest(data.title, data.description, state, reward, item, data.progress);
            }

            if (quest != null) {
                quest.setOwnerName(data.ownerNPC);
                this.player.setActiveQuest(quest);
            }
        }

        for (String title : save.getCompletedQuestTitles()) {
            Quest dummy = new Quest(title, "Completed in past.");
            dummy.setCurrentState(QuestState.COMPLETED);
            this.player.getCompletedQuests().add(dummy);
        }

        try {
            generateRooms();
            loadNPCs();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        this.currentRoomX = 0;
        this.currentRoomY = 0;
        if (!save.isEmpty()) {
            this.currentRoomX = save.getRoomID().getX();
            this.currentRoomY = save.getRoomID().getY();
        }
    }

    private void generateRooms() throws IOException {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                rooms[x][y] = new Room(roomWidth, roomHeight, x, y);
                //rooms[x][y].addEnemy(EnemyFactory.createZombie(roomWidth / 2 + 10, roomHeight / 2 + 10));
            }
        }

        RoomParser roomParser = new RoomParser("/Rooms/rooms.txt", rooms, roomWidth, roomHeight, save);
        roomParser.parseRooms();
        this.rooms = roomParser.getRooms();
    }

    private void loadNPCs() throws IOException {
        NPCParser parser = new NPCParser("/NPCs/npcs.txt", this.save);
        List<NPCParser.NPCData> npcDataList = parser.parse();

        for (NPCParser.NPCData data : npcDataList) {
            int roomX = data.roomID.getX();
            int roomY = data.roomID.getY();

            if (roomX >= 0 && roomX < width && roomY >= 0 && roomY < height) {
                rooms[roomX][roomY].addNPC(data.npc);
            }
        }
    }

    public Room getCurrentRoom() {
        return rooms[currentRoomX][currentRoomY];
    }

    public void changeRoom(int dx, int dy) {
        int newX = currentRoomX + dx;
        int newY = currentRoomY + dy;

        if (newX >= 0 && newX < width && newY >= 0 && newY < height) {
            currentRoomX = newX;
            currentRoomY = newY;
        }
    }

    public PlayerCharacter getPlayer() {
        return player;
    }

    public SwordAttack getCurrentAttack() {
        return currentAttack;
    }

    public void setAttack(SwordAttack attack) {
        this.currentAttack = attack;
    }
}