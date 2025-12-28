package controller.world;

import game.Game;
import model.Inventory;
import model.enums.Command;
import model.enums.Direction;
import model.saves.Save;
import model.world.Room;
import model.world.World;
import model.world.elements.Position;
import model.world.elements.item.Item;
import model.world.elements.npc.NPC;
import model.world.elements.obstacles.EmptySpace;
import model.world.elements.obstacles.LockedDoor;
import model.world.elements.obstacles.Wall;
import model.world.elements.player.PlayerCharacter;
import model.world.elements.player.SwordAttack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;

import static org.mockito.Mockito.*;

class PlayerCharacterControllerTest {
    private PlayerCharacterController controller;
    @Mock private PlayerCharacter playerMock;
    @Mock private World worldMock;
    @Mock private Game gameMock;
    @Mock private Save saveMock;
    @Mock private Room roomMock;
    @Mock private Inventory invMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Configurações básicas que o teu controller exige
        when(gameMock.getSave()).thenReturn(saveMock);
        when(worldMock.getCurrentRoom()).thenReturn(roomMock);
        when(worldMock.getPlayer()).thenReturn(playerMock);
        when(roomMock.getRoomID()).thenReturn(new Position(0, 0));

        // Estado inicial do Player
        when(playerMock.getPosition()).thenReturn(new Position(5, 5));
        when(playerMock.getInventory()).thenReturn(invMock);
        when(playerMock.getFacing()).thenReturn(Direction.DOWN);

        controller = new PlayerCharacterController(playerMock, worldMock);
    }

    @Test
    void testMoveUpToEmptySpace() {
        // O teu controller chama positionElement(nextX, nextY)
        when(roomMock.positionElement(5, 4)).thenReturn(new EmptySpace(5, 4));

        controller.update(gameMock, Command.UP);

        verify(playerMock).setFacing(Direction.UP);
        // Validamos que setPosition foi chamado com as coordenadas certas
        verify(playerMock).setPosition(argThat(p -> p.getX() == 5 && p.getY() == 4));
    }

    @Test
    void testOpenLockedDoorWithKey() {
        Item key = new Item("Boss Key");
        LockedDoor doorMock = mock(LockedDoor.class);
        when(doorMock.getKey()).thenReturn(key);

        // Simular a porta no caminho
        when(roomMock.positionElement(5, 6)).thenReturn(doorMock);
        // Simular que o player tem a chave
        when(invMock.hasItem(key)).thenReturn(true);

        controller.update(gameMock, Command.DOWN);

        verify(doorMock).setOpened(true);
        verify(saveMock).addOpenedDoor(0, 0, 5, 6);
    }

    @Test
    void testAttackFlow() {
        // O teu controller verifica estas 3 condições para atacar
        when(playerMock.canAttack()).thenReturn(true);
        when(worldMock.getCurrentAttack()).thenReturn(null); // Sem ataque ativo
        when(playerMock.getFacing()).thenReturn(Direction.UP);

        // O cálculo do ataque no teu código chama isAttackBlocked que usa positionObstacle
        when(roomMock.positionObstacle(5, 4)).thenReturn(new EmptySpace(5, 4));

        controller.update(gameMock, Command.ATTACK);

        // Verifica se o ataque foi disparado
        verify(worldMock).setAttack(any(SwordAttack.class));
        verify(playerMock).setAttackCooldown(30);
    }

    @Test
    void testInteractWithNPC() {
        NPC npcMock = mock(NPC.class);
        when(playerMock.getFacing()).thenReturn(Direction.UP);
        // O teu código chama getNPCAt(targetX, targetY)
        when(roomMock.getNPCAt(5, 4)).thenReturn(npcMock);

        controller.update(gameMock, Command.INTERACT);

        verify(npcMock).interact(playerMock);
    }
}