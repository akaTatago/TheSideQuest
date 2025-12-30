package model.world.parsers;

import model.world.elements.Position;
import model.world.elements.Sprite;
import model.world.elements.item.ItemFactory;
import model.world.elements.enemy.EnemyType;
import model.saves.Save;
import model.world.elements.item.Item;
import model.world.elements.obstacles.*;
import model.world.elements.enemy.Enemy;
import model.world.elements.enemy.EnemyFactory;
import model.world.Room;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class RoomParser {
    private BufferedReader bufferedReader;
    private Room[][] rooms;
    private int roomWidth;
    private int roomHeight;
    private enum states {READY, POS, EXTRA, DESIGN};
    private Save save;

    public RoomParser(String fileName, Room[][] rooms, int roomWidth, int roomHeight, Save save) throws IOException {
        InputStream inputStream = getClass().getResourceAsStream(fileName);
        bufferedReader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(inputStream)));
        this.rooms = rooms;
        this.roomWidth = roomWidth;
        this.roomHeight = roomHeight;
        this.save = save;
    }

    public void parseRooms() throws IOException {
        String line;
        int x = -1, y = -1;
        int roomY = 0;
        int ld = 0, k = 0;
        states state = states.READY;
        Room room = null;
        List<LockedDoor> lockedDoors = null;
        List<Item> keys = null;

        while( (line = bufferedReader.readLine()) != null)
        {
            if (line.contains("new room")) { // Prepare to read the room's position
                if (state != states.READY) throw new RuntimeException();
                room = new Room(roomWidth, roomHeight);
                room.setObstacles(new ArrayList<>()); // remove the default walls all round
                lockedDoors = new ArrayList<>();
                keys = new ArrayList<>();
                roomY = 0;
                ld = 0;
                k = 0;

                state = states.POS;
                continue;
            }
            if (line.contains("end room")) { // Nothing more to read; Prepare for next room (if next room exists)
                if (room == null || x == -1 || y == -1 || state != states.DESIGN) throw new RuntimeException();

                room.addLockedDoors(lockedDoors);
                room.setRoomID(new Position(x, y));

                rooms[x][y] = room;

                room = null;
                lockedDoors = null;
                keys = null;

                state = states.READY;
                continue;
            }

            if (line.contains("end extra")) { // No more extras; Change state to design
                state = states.DESIGN;
                continue;
            } else if (line.contains("extra")) { // Prepare to read extras
                if (state != states.EXTRA) throw new RuntimeException();
                state = states.EXTRA;
                continue;
            }

            if (line.contains("design") && (state == states.EXTRA || state == states.DESIGN)) { // Prepare to read design
                state = states.DESIGN;
                continue;
            }

            if (state == states.POS) { // Read the room's position and prepare to read its contents
                String[] StrXY = line.split(",");
                x = Integer.parseInt(StrXY[0]);
                y = Integer.parseInt(StrXY[1]);
                state = states.EXTRA;
                continue;
            }

            if (state == states.EXTRA) { // Read the extras
                if (!line.isEmpty()) {
                    String[] extra = line.split(":");
                    String type = extra[0];
                    String[] properties = extra[1].split(",");
                    for (String propertyS : properties) {
                        String[] property = propertyS.split("-");
                        String attribute = property[0];
                        String value = property[1];
                        if (type.equals("lockedDoor")) {
                            Item key = new Item(value);
                            lockedDoors.add(new LockedDoor(0, 0, key));
                        }
                        if (type.equals("key")) {
                            Item key = new Item(value);
                            keys.add(key);
                        }
                    }
                }
            }

            if (state == states.DESIGN) { // "Build" the room
                for(int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);
                    Item item = ItemFactory.createItem(c, i, roomY);
                    if (item != null) {
                        if (item.getName().equals("key")) {
                            String keyName = Objects.requireNonNull(keys).get(k).getName();
                            item.setName(keyName);

                            String hexColor = getHexColorFromName(keyName);
                            item.setSprite(new Sprite("K", hexColor));
                            k++;
                        }

                        String itemID = x + "_" + y + "_" + i + "_" + roomY + "_" + item.getName();
                        if (!save.getCollectedItems().contains(itemID)) {
                            room.addItem(item);
                        }
                    }

                    else if (c == '#') {
                        room.addObstacle(new Wall(i, roomY));
                    }
                    else if (c == 'W') {
                        room.addObstacle(new Water(i, roomY));
                    }
                    else if (c == 'H'){
                        room.addObstacle(new Hole(i, roomY));
                    }
                    else if (c == 'L') {
                        LockedDoor door = Objects.requireNonNull(lockedDoors).get(ld);
                        door.setPosition(new Position(i, roomY));
                        List<Integer> doorID = Arrays.asList(x, y, i, roomY);
                        if (save.getOpenedDoors().contains(doorID)) {
                            door.setOpened(true);
                        }
                        //room.addObstacle(door);
                        ld++;
                    }

                    else if (c == 'Z' || c == 'S') {
                        String enemyID = x + "_" + y + "_" + i + "_" + roomY;

                        if (!save.getDeadEnemies().contains(enemyID)) {
                            EnemyType type = (c == 'Z') ? EnemyType.ZOMBIE : EnemyType.SCOUT;
                            Enemy enemy = EnemyFactory.createEnemy(type, i, roomY);
                            room.addEnemy(enemy);
                        }
                    }
                }
                roomY++;
            }
        }
    }

    private String getHexColorFromName(String name) {
        String color = name.split(" ")[0].toLowerCase(); // Selects the first word (ex.: 'red')

        return switch (color) {
            case "black"   -> "#000000";
            case "red"     -> "#FF0000";
            case "green"   -> "#00FF00";
            case "yellow"  -> "#FFFF00"; // Or #FFD700 for golden
            case "blue"    -> "#0000FF";
            case "magenta" -> "#FF00FF";
            case "cyan"    -> "#00FFFF";
            case "white"   -> "#FFFFFF";
            default        -> "#FFFFFF"; // Default color if no match is found
        };
    }

    public Room[][] getRooms() {
        return rooms;
    }
}