package controller;

import controller.world.PlayerCharacterController;
import game.Game;
import model.world.elements.Position;
import model.world.elements.item.Item;
import model.world.elements.npc.NPC;
import model.world.elements.player.PlayerCharacter;
import model.world.elements.obstacles.EmptySpace;
import model.world.elements.obstacles.LockedDoor;
import model.world.elements.obstacles.Wall;
import model.enums.Command;
import model.enums.Direction;
import model.inventory.Inventory;
import model.world.Room;
import model.saves.Save;
import model.world.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class PlayerCharacterControllerTest {

    private PlayerCharacterController controller;

    @Mock
    private PlayerCharacter playerMock;

    @Mock
    private World worldMock;

    @Mock
    private Game gameMock;

    @Mock
    private Save saveMock;

    @Mock
    private Room roomMock;

    @Mock
    private Inventory inventoryMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // 1. Configurar Game e Save
        when(gameMock.getSave()).thenReturn(saveMock);

        // 2. Configurar World e Room
        when(worldMock.getCurrentRoom()).thenReturn(roomMock);
        // CRUCIAL: O ID da sala não pode ser null para o Save funcionar
        when(roomMock.getRoomID()).thenReturn(new Position(0, 0));

        // 3. CRUCIAL: Configurar World para devolver o Player
        // O teu Controller chama world.getPlayer().getInventory(), por isso esta linha é OBRIGATÓRIA
        when(worldMock.getPlayer()).thenReturn(playerMock);

        // 4. Configurar Player
        when(playerMock.getPosition()).thenReturn(new Position(5, 5));
        when(playerMock.getInventory()).thenReturn(inventoryMock);
        when(playerMock.getFacing()).thenReturn(Direction.DOWN);

        controller = new PlayerCharacterController(playerMock, worldMock);
    }

    @Test
    void testMoveUpToEmptySpace() {
        // Cenário: Posição (5, 4) é um espaço vazio
        when(roomMock.positionObstacle(5, 4)).thenReturn(new EmptySpace(5, 4));

        controller.update(gameMock, Command.UP);

        // Verificar
        verify(playerMock).setFacing(Direction.UP);
        verify(playerMock).setPosition(new Position(5, 4));
        verify(saveMock).setPlayerPosition(new Position(5, 4));
    }

    @Test
    void testMoveRightIntoWall() {
        // Cenário: Posição (6, 5) é uma Parede
        when(roomMock.positionObstacle(6, 5)).thenReturn(new Wall(6, 5));

        controller.update(gameMock, Command.RIGHT);

        // Verificar
        verify(playerMock).setFacing(Direction.RIGHT);
        verify(playerMock, never()).setPosition(new Position(6, 5));
    }

    @Test
    void testPickUpItem() {
        // Cenário: O jogador move-se para a direita (6, 5) onde há um item
        when(roomMock.positionObstacle(6, 5)).thenReturn(new EmptySpace(6, 5));

        List<Item> items = new ArrayList<>();
        Item coin = new Item(6, 5, "Coin", null);
        items.add(coin);
        when(roomMock.getItems()).thenReturn(items);

        controller.update(gameMock, Command.RIGHT);

        verify(playerMock).setPosition(new Position(6, 5));
        verify(inventoryMock).addItem(coin, 1);
        assert(items.isEmpty());
    }

    @Test
    void testOpenLockedDoorWithKey() {
        // 1. Cenário: Porta trancada em (5, 6)
        Item key = new Item("Boss Key");
        LockedDoor doorMock = mock(LockedDoor.class);

        when(doorMock.getKey()).thenReturn(key);
        when(roomMock.positionObstacle(5, 6)).thenReturn(doorMock);

        // 2. Simular que o jogador TEM a chave
        // Usamos eq(key) para garantir que o Mockito compara corretamente
        when(inventoryMock.hasItem(eq(key))).thenReturn(true);

        controller.update(gameMock, Command.DOWN);

        // 3. Verificações
        verify(doorMock).setOpened(true);
        // Verifica se guardou no save (RoomID 0,0 | Porta 5,6)
        verify(saveMock).addOpenedDoor(0, 0, 5, 6);
    }

    @Test
    void testFailToOpenLockedDoorWithoutKey() {
        // 1. Cenário: Porta trancada em (5, 6)
        Item key = new Item("Boss Key");
        LockedDoor doorMock = mock(LockedDoor.class);

        when(doorMock.getKey()).thenReturn(key);
        when(roomMock.positionObstacle(5, 6)).thenReturn(doorMock);

        // 2. Simular que o jogador NÃO tem a chave
        when(inventoryMock.hasItem(eq(key))).thenReturn(false);

        controller.update(gameMock, Command.DOWN);

        // 3. Verificações
        verify(doorMock, never()).setOpened(true);
        verify(playerMock, never()).setPosition(new Position(5, 6));
        verify(saveMock, never()).addOpenedDoor(anyInt(), anyInt(), anyInt(), anyInt());
    }

    @Test
    void testAttack() {
        when(playerMock.canAttack()).thenReturn(true);
        when(playerMock.getFacing()).thenReturn(Direction.LEFT);
        when(worldMock.getCurrentAttack()).thenReturn(null);

        controller.update(gameMock, Command.ATTACK);

        // Verifica se criou ataque na posição (4, 5)
        verify(worldMock).setAttack(argThat(attack ->
                attack.getPosition().equals(new Position(4, 5))
        ));
        verify(playerMock).setAttackCooldown(30);
    }

    @Test
    void testInteractWithNPC() {
        when(playerMock.getFacing()).thenReturn(Direction.UP);
        NPC npcMock = mock(NPC.class);
        when(roomMock.getNPCAt(5, 4)).thenReturn(npcMock);

        controller.update(gameMock, Command.INTERACT);

        verify(npcMock).interact(playerMock);
    }
}