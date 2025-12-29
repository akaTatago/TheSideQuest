package model.world.parsers;

import com.googlecode.lanterna.TextColor;
import model.saves.Save;
import model.world.Room;
import model.world.elements.Position;
import model.world.elements.enemy.EnemyType;
import model.world.elements.item.Item;
import model.world.elements.obstacles.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoomParserTest {

    private RoomParser parser;
    private Room[][] rooms;
    private final int WIDTH = 120;
    private final int HEIGHT = 40;

    @Mock
    private Save saveMock;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);

        rooms = new Room[2][2];

        when(saveMock.getCollectedItems()).thenReturn(new HashSet<>());
        when(saveMock.getDeadEnemies()).thenReturn(new HashSet<>());
        when(saveMock.getOpenedDoors()).thenReturn(new ArrayList<>());

        parser = new RoomParser("/Rooms/rooms-test.txt", rooms, WIDTH, HEIGHT, saveMock);
        parser.parseRooms();
    }

    // ─────────────────────────────────────────────────────────────
    // ROOM (0,0)
    // ─────────────────────────────────────────────────────────────

    @Test
    void room00_shouldHaveCorrectRoomID() {
        // Mata: setRoomID
        assertEquals(new Position(0, 0), rooms[0][0].getRoomID());
    }

    @Test
    void room00_shouldNotContainDefaultWalls() {
        Room room = rooms[0][0];

        boolean hasWallAtBorder = room.getObstacles().stream()
                .anyMatch(o -> o instanceof Wall &&
                        (o.getPosition().getX() == 0 &&
                         o.getPosition().getY() == 0));

        assertFalse(hasWallAtBorder);
        // it only checks if there is no wall at (0, 0), but that's enough
    }

    @Test
    void room00_shouldContainMagentaKeyWithCorrectColor() {
        Item key = rooms[0][0].getItems().stream()
                .filter(i -> i.getName().equals("magenta key"))
                .findFirst()
                .orElseThrow();

        assertEquals(new TextColor.RGB(255, 0, 255), key.getSprite().getColor());
    }

    @Test
    void room00_shouldContainOnlyZombies() {
        assertTrue(
                rooms[0][0].getEnemies().stream()
                        .allMatch(e -> e.getEnemyType() == EnemyType.ZOMBIE),
                "Room (0,0) só deve conter zombies"
        );
    }

    @Test
    void room00_shouldIncreaseYBetweenDesignLines() {
        int minY = rooms[0][0].getItems().stream()
                .mapToInt(i -> i.getPosition().getY())
                .min()
                .orElseThrow();

        int maxY = rooms[0][0].getItems().stream()
                .mapToInt(i -> i.getPosition().getY())
                .max()
                .orElseThrow();

        assertTrue(maxY > minY);
    }

    @Test
    void room00_obstacleTypes() {
        assertTrue(rooms[0][0].getObstacles().stream().anyMatch(o -> o instanceof Wall));
        assertTrue(rooms[0][0].getObstacles().stream().anyMatch(o -> o instanceof Water));
        assertFalse(rooms[0][0].getObstacles().stream().anyMatch(o -> o instanceof Hole));
    }

    // ─────────────────────────────────────────────────────────────
    // ROOM (0,1)
    // ─────────────────────────────────────────────────────────────

    @Test
    void room01_shouldHaveTwoLockedDoorsWithCorrectKeys() {
        List<LockedDoor> doors = rooms[0][1].getObstacles().stream()
                .filter(o -> o instanceof LockedDoor)
                .map(o -> (LockedDoor) o)
                .toList();

        assertEquals(2, doors.size());

        List<String> keyNames = doors.stream()
                .map(d -> d.getKey().getName())
                .toList();

        assertTrue(keyNames.contains("green key"));
        assertTrue(keyNames.contains("red key"));
    }

    @Test
    void room01_shouldContainLockedDoorsAsObstacles() {
        Room room = rooms[0][1];

        long lockedDoorCount = room.getObstacles().stream()
                .filter(o -> o instanceof LockedDoor)
                .count();

        assertEquals(2, lockedDoorCount);
    }

    @Test
    void room01_shouldContainRedKeyFromExtras() {
        Item key = rooms[0][1].getItems().stream()
                .filter(i -> i.getName().equals("red key"))
                .findFirst()
                .orElseThrow();

        assertNotNull(key);
    }

    @Test
    void room01_shouldContainZombieAndScout() {
        boolean hasZombie = rooms[0][1].getEnemies().stream()
                .anyMatch(e -> e.getEnemyType() == EnemyType.ZOMBIE);

        boolean hasScout = rooms[0][1].getEnemies().stream()
                .anyMatch(e -> e.getEnemyType() == EnemyType.SCOUT);

        assertTrue(hasZombie);
        assertTrue(hasScout);
    }

    @Test
    void room01_obstacleTypes() {
        assertTrue(rooms[0][1].getObstacles().stream().anyMatch(o -> o instanceof Wall));
        assertFalse(rooms[0][1].getObstacles().stream().anyMatch(o -> o instanceof Water));
        assertTrue(rooms[0][1].getObstacles().stream().anyMatch(o -> o instanceof Hole));
    }

    @Test
    void room01_elementsShouldHaveDifferentYPositions() {
        List<LockedDoor> doors = rooms[0][1].getObstacles().stream()
                .filter(o -> o instanceof LockedDoor)
                .map(o -> (LockedDoor) o)
                .toList();

        assertNotEquals(
                doors.get(0).getPosition().getY(),
                doors.get(1).getPosition().getY()
        );
    }

    @Test
    void room01_1stLockedDoorShouldHaveCorrectPosition() {
        Room room = rooms[0][1];

        LockedDoor door = room.getObstacles().stream()
                .filter(o -> o instanceof LockedDoor)
                .map(o -> (LockedDoor) o)
                .findFirst()
                .orElseThrow();

        assertEquals(59, door.getPosition().getX());
        assertEquals(2, door.getPosition().getY());
    }

    @Test
    void room01_lockedDoorShouldBeOpenedIfInSave() throws IOException {
        rooms = new Room[2][2];

        Save save = new Save("test");
        save.addOpenedDoor(0, 1, 59, 2);

        parser = new RoomParser("/Rooms/rooms-test.txt", rooms, WIDTH, HEIGHT, save);
        parser.parseRooms();

        LockedDoor door = rooms[0][1].getObstacles().stream()
                .filter(o -> o instanceof LockedDoor)
                .map(o -> (LockedDoor) o)
                .filter(d -> d.getPosition().equals(new Position(59, 2)))
                .findFirst()
                .orElseThrow();

        assertTrue(door.isOpen());
    }

    // ─────────────────────────────────────────────────────────────
    // ROOM (1,0)
    // ─────────────────────────────────────────────────────────────

    @Test
    void getHexColorFromNameTest() {
        List<Item> keys = rooms[1][0].getItems().stream()
                .filter(i -> i.getName().contains("key"))
                .toList();

        assertEquals(9, keys.size());

        List<String> keyNames = keys.stream()
                .map(Item::getName)
                .toList();

        assertTrue(keyNames.contains("black key"));
        assertTrue(keyNames.contains("red key"));
        assertTrue(keyNames.contains("green key"));
        assertTrue(keyNames.contains("yellow key"));
        assertTrue(keyNames.contains("blue key"));
        assertTrue(keyNames.contains("magenta key"));
        assertTrue(keyNames.contains("cyan key"));
        assertTrue(keyNames.contains("white key"));
        assertTrue(keyNames.contains("nonexistentcolor key"));

        for (Item key : keys) {
            if (key.getName().contains("black key"))
                assertEquals(new TextColor.RGB(0, 0, 0), key.getSprite().getColor());
            if (key.getName().contains("red key"))
                assertEquals(new TextColor.RGB(255, 0, 0), key.getSprite().getColor());
            if (key.getName().contains("green key"))
                assertEquals(new TextColor.RGB(0, 255, 0), key.getSprite().getColor());
            if (key.getName().contains("yellow key"))
                assertEquals(new TextColor.RGB(255, 255, 0), key.getSprite().getColor());
            if (key.getName().contains("blue key"))
                assertEquals(new TextColor.RGB(0, 0, 255), key.getSprite().getColor());
            if (key.getName().contains("magenta key"))
                assertEquals(new TextColor.RGB(255, 0, 255), key.getSprite().getColor());
            if (key.getName().contains("cyan key"))
                assertEquals(new TextColor.RGB(0, 255, 255), key.getSprite().getColor());
            if (key.getName().contains("white key"))
                assertEquals(new TextColor.RGB(255, 255, 255), key.getSprite().getColor());
            if (key.getName().contains("nonexistentcolor key"))
                assertEquals(new TextColor.RGB(255, 255, 255), key.getSprite().getColor());
        }

    }
}
