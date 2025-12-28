package model.world;

import model.world.elements.Element;
import model.world.elements.Position;
import model.world.elements.enemy.Enemy;
import model.world.elements.item.Item;
import model.world.elements.npc.NPC;
import model.world.elements.obstacles.EmptySpace;
import model.world.elements.obstacles.LockedDoor;
import model.world.elements.obstacles.Obstacle;
import model.world.elements.obstacles.Wall;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

class RoomTest {

    @Test
    void testRoomInitializationAndWalls() {

        int width = 10;
        int height = 10;
        Room room = new Room(width, height);

        Assertions.assertEquals(width, room.getWidth());
        Assertions.assertEquals(height, room.getHeight());

        int expectedWalls = (width * 2) + ((height - 2) * 2);
        Assertions.assertEquals(expectedWalls, room.getObstacles().size());


        Assertions.assertFalse(room.isPositionFree(0, 0));
        Assertions.assertFalse(room.isPositionFree(9, 9));


        Assertions.assertTrue(room.isPositionFree(5, 5));
    }

    @Test
    void testIsPositionFreeWithEntities() {
        Room room = new Room(10, 10);


        Enemy mockEnemy = Mockito.mock(Enemy.class);
        Mockito.when(mockEnemy.getPosition()).thenReturn(new Position(2, 2));
        room.addEnemy(mockEnemy);

        Assertions.assertFalse(room.isPositionFree(2, 2), "A posição deve estar ocupada por um inimigo");


        NPC mockNPC = Mockito.mock(NPC.class);
        Mockito.when(mockNPC.getPosition()).thenReturn(new Position(3, 3));
        room.addNPC(mockNPC);

        Assertions.assertFalse(room.isPositionFree(3, 3), "A posição deve estar ocupada por um NPC");


        Assertions.assertTrue(room.isPositionFree(4, 4), "Posição sem nada deve ser livre");
    }

    @Test
    void testLockedDoorInteraction() {
        Room room = new Room(10, 10);
        LockedDoor mockDoor = Mockito.mock(LockedDoor.class);
        Mockito.when(mockDoor.getPosition()).thenReturn(new Position(5, 5));

        room.addObstacle(mockDoor);


        Mockito.when(mockDoor.isOpen()).thenReturn(false);
        Assertions.assertFalse(room.isPositionFree(5, 5), "Porta fechada deve bloquear movimento");


        Mockito.when(mockDoor.isOpen()).thenReturn(true);
        Assertions.assertTrue(room.isPositionFree(5, 5), "Porta aberta deve permitir movimento");
    }

    @Test
    void testPositionElementPriority() {
        Room room = new Room(10, 10);

        Enemy mockEnemy = Mockito.mock(Enemy.class);
        Mockito.when(mockEnemy.getPosition()).thenReturn(new Position(2, 2));
        room.addEnemy(mockEnemy);


        NPC mockNPC = Mockito.mock(NPC.class);
        Mockito.when(mockNPC.getPosition()).thenReturn(new Position(3, 3));
        room.addNPC(mockNPC);

        Element element1 = room.positionElement(2, 2);
        Assertions.assertTrue(element1 instanceof Enemy);

        Element element2 = room.positionElement(3, 3);
        Assertions.assertTrue(element2 instanceof NPC);

        Element element3 = room.positionElement(0, 0); // Parede
        Assertions.assertTrue(element3 instanceof Obstacle); // Ou Wall especificamente

        Element element4 = room.positionElement(5, 5); // Vazio
        Assertions.assertTrue(element4 instanceof EmptySpace);
    }

    @Test
    void testItemsDoNotBlockMovement() {
        Room room = new Room(10, 10);

        Item mockItem = Mockito.mock(Item.class);

        room.addItem(mockItem);

        Assertions.assertTrue(room.isPositionFree(5, 5));
        Assertions.assertEquals(1, room.getItems().size());
    }

    @Test
    void testGetNPCAt() {
        Room room = new Room(10, 10);
        NPC mockNPC = Mockito.mock(NPC.class);
        Mockito.when(mockNPC.getPosition()).thenReturn(new Position(4, 5));

        room.addNPC(mockNPC);

        Assertions.assertEquals(mockNPC, room.getNPCAt(4, 5));
        Assertions.assertNull(room.getNPCAt(1, 1));
    }

    @Test
    void testRoomID() {
        Room room = new Room(10, 10, 5, 8);
        Assertions.assertEquals(5, room.getRoomID().getX());
        Assertions.assertEquals(8, room.getRoomID().getY());

        room.setRoomID(new Position(1, 1));
        Assertions.assertEquals(1, room.getRoomID().getX());
    }
}