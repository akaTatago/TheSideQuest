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
        // Cria uma sala 10x10
        int width = 10;
        int height = 10;
        Room room = new Room(width, height);

        Assertions.assertEquals(width, room.getWidth());
        Assertions.assertEquals(height, room.getHeight());

        // Cálculo de paredes (Perímetro):
        // Topo (10) + Fundo (10) + Laterais Esquerda (8) + Laterais Direita (8) = 36
        // Nota: O loop das laterais vai de 1 a height-2
        int expectedWalls = (width * 2) + ((height - 2) * 2);
        Assertions.assertEquals(expectedWalls, room.getObstacles().size());

        // Verifica se os cantos têm paredes (Obstacle)
        Assertions.assertFalse(room.isPositionFree(0, 0));
        Assertions.assertFalse(room.isPositionFree(9, 9));

        // Verifica se o meio da sala está vazio
        Assertions.assertTrue(room.isPositionFree(5, 5));
    }

    @Test
    void testIsPositionFreeWithEntities() {
        Room room = new Room(10, 10);

        // 1. Testar Inimigo
        Enemy mockEnemy = Mockito.mock(Enemy.class);
        Mockito.when(mockEnemy.getPosition()).thenReturn(new Position(2, 2));
        room.addEnemy(mockEnemy);

        Assertions.assertFalse(room.isPositionFree(2, 2), "A posição deve estar ocupada por um inimigo");

        // 2. Testar NPC
        NPC mockNPC = Mockito.mock(NPC.class);
        Mockito.when(mockNPC.getPosition()).thenReturn(new Position(3, 3));
        room.addNPC(mockNPC);

        Assertions.assertFalse(room.isPositionFree(3, 3), "A posição deve estar ocupada por um NPC");

        // 3. Testar Posição Vazia
        Assertions.assertTrue(room.isPositionFree(4, 4), "Posição sem nada deve ser livre");
    }

    @Test
    void testLockedDoorInteraction() {
        Room room = new Room(10, 10);
        LockedDoor mockDoor = Mockito.mock(LockedDoor.class);
        Mockito.when(mockDoor.getPosition()).thenReturn(new Position(5, 5));

        room.addObstacle(mockDoor);

        // Caso 1: Porta Fechada -> Não é livre (é como uma parede)
        Mockito.when(mockDoor.isOpen()).thenReturn(false);
        Assertions.assertFalse(room.isPositionFree(5, 5), "Porta fechada deve bloquear movimento");

        // Caso 2: Porta Aberta -> É livre (pode-se andar por cima)
        Mockito.when(mockDoor.isOpen()).thenReturn(true);
        Assertions.assertTrue(room.isPositionFree(5, 5), "Porta aberta deve permitir movimento");
    }

    @Test
    void testPositionElementPriority() {
        Room room = new Room(10, 10);

        // Adicionar um inimigo em (2,2)
        Enemy mockEnemy = Mockito.mock(Enemy.class);
        Mockito.when(mockEnemy.getPosition()).thenReturn(new Position(2, 2));
        room.addEnemy(mockEnemy);

        // Adicionar um NPC em (3,3)
        NPC mockNPC = Mockito.mock(NPC.class);
        Mockito.when(mockNPC.getPosition()).thenReturn(new Position(3, 3));
        room.addNPC(mockNPC);

        // Verificar retorno do Elemento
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
        // Assumindo que Item não tem getPosition usado no isPositionFree,
        // mas vamos garantir que adicionar itens não afeta a lógica de movimento.
        room.addItem(mockItem);

        // A posição 5,5 tem um item (abstratamente), mas logicamente no código
        // o método isPositionFree NÃO verifica a lista de items.
        // Isto significa que o jogador pode andar "em cima" dos itens.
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