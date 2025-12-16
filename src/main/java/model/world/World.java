package model.world;

import model.elements.EnemyFactory;
import model.elements.PlayerCharacter;
import model.elements.SwordAttack;

import java.io.IOException;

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
    private SavesParser savesParser;
    private String currentSave;

    public World(int width, int height, int roomWidth, int roomHeight) {
        this.width = width;
        this.height = height;
        this.rooms = new Room[width][height];

        this.roomWidth = roomWidth;
        this.roomHeight = roomHeight-8;

        this.savesParser = new SavesParser();
        if (!savesParser.hasSaves()) {

        }

        this.player = new PlayerCharacter(roomWidth / 2, roomHeight / 2);
        //fixme player spawn at last pos
        this.currentAttack = null;

        try {
            generateRooms();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        this.currentRoomX = 0;
        this.currentRoomY = 0;
        //fixme
    }

    private void generateRooms() throws IOException {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                rooms[x][y] = new Room(roomWidth, roomHeight);
                rooms[x][y].addEnemy(EnemyFactory.createZombie(roomWidth / 2 + 10, roomHeight / 2 + 10));
            }
        }

        RoomParser roomParser = new RoomParser("/Rooms/rooms.txt", rooms, roomWidth, roomHeight);
        roomParser.parseRooms();
        this.rooms = roomParser.getRooms();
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