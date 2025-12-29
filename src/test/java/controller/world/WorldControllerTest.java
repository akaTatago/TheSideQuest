package controller.world;

import game.Game;
import model.Inventory;
import model.enums.Command;
import model.saves.Save;
import model.world.Room;
import model.world.World;
import model.world.elements.Position;
import model.world.elements.enemy.Enemy;
import model.world.elements.player.PlayerCharacter;
import model.world.elements.player.SwordAttack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import states.menus.GameOverState;
import states.menus.PauseMenuState;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class WorldControllerTest {
    private WorldController controller;

    @Mock private Game gameMock;
    @Mock private World worldMock;
    @Mock private Save saveMock;
    @Mock private PlayerCharacter playerMock;
    @Mock private Room roomMock;
    @Mock private Inventory invMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        when(gameMock.getSave()).thenReturn(saveMock);
        when(worldMock.getPlayer()).thenReturn(playerMock);
        when(worldMock.getCurrentRoom()).thenReturn(roomMock);


        when(playerMock.getInventory()).thenReturn(invMock);
        when(invMock.isEmpty()).thenReturn(true);
        when(saveMock.getInventory()).thenReturn(invMock);
        when(playerMock.getCompletedQuests()).thenReturn(new ArrayList<>());


        when(roomMock.getRoomID()).thenReturn(new Position(0, 0));
        when(roomMock.getWidth()).thenReturn(20);
        when(roomMock.getHeight()).thenReturn(20);
        when(roomMock.getEnemies()).thenReturn(new ArrayList<>());

        when(playerMock.getPosition()).thenReturn(new Position(10, 10));
        when(playerMock.getHealth()).thenReturn(10);

        controller = new WorldController(worldMock);
    }

    @Test
    void testGameOverState() {
        // No teu código: if(health == 0) game.clearAndSetState(new GameOverState())
        when(playerMock.getHealth()).thenReturn(0);

        controller.update(gameMock, Command.NONE);


        verify(gameMock).clearAndSetState(any(GameOverState.class));
    }

    @Test
    void testPauseState() {
        controller.update(gameMock, Command.PAUSE);
        verify(gameMock).setState(any(PauseMenuState.class));
    }

    @Test
    void testAttackHitsEnemy() {
        Position playerPos = new Position(10, 10);
        Position enemyPos = new Position(11, 10);
        when(playerMock.getPosition()).thenReturn(playerPos);

        SwordAttack attack = mock(SwordAttack.class);
        when(attack.isActive()).thenReturn(true);
        when(attack.hasHit()).thenReturn(false);
        when(attack.getDamage()).thenReturn(5);
        when(attack.getAffectedPositions()).thenReturn(Collections.singletonList(enemyPos));

        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(enemyPos);
        when(enemy.getHealth()).thenReturn(10);

        List<Enemy> enemies = new ArrayList<>(Collections.singletonList(enemy));
        when(roomMock.getEnemies()).thenReturn(enemies);
        when(worldMock.getCurrentAttack()).thenReturn(attack);
        when(roomMock.isPositionFree(anyInt(), anyInt())).thenReturn(true);

        controller.update(gameMock, Command.NONE);

        verify(enemy).decreaseHealth(5);
        verify(attack).setHasHit(true);

        verify(enemy).setPosition(any(Position.class));
    }

    @Test
    void testAttackKillsEnemy() {
        Position enemyPos = new Position(11, 10);

        SwordAttack attack = mock(SwordAttack.class);
        when(attack.isActive()).thenReturn(true);
        when(attack.getAffectedPositions()).thenReturn(Collections.singletonList(enemyPos));

        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(enemyPos);
        when(enemy.getSpawnPosition()).thenReturn(new Position(1, 1));

        when(enemy.getHealth()).thenReturn(0);
        when(enemy.getDropChance()).thenReturn(0.0);

        List<Enemy> enemies = new ArrayList<>(Collections.singletonList(enemy));
        when(roomMock.getEnemies()).thenReturn(enemies);
        when(worldMock.getCurrentAttack()).thenReturn(attack);

        controller.update(gameMock, Command.NONE);

        assertTrue(enemies.isEmpty(), "O inimigo deveria ter sido removido da lista");

        verify(saveMock).addDeadEnemy(eq("0_0_1_1"));
    }

    @Test
    void testRoomTransitionRight() {

        Position playerPos = new Position(19, 10);
        when(playerMock.getPosition()).thenReturn(playerPos);


        Position nextRoomID = new Position(1, 0);
        when(roomMock.getRoomID()).thenReturn(nextRoomID);


        controller.update(gameMock, Command.NONE);

        verify(worldMock).changeRoom(1, 0);


        verify(saveMock).setRoomID(nextRoomID);


        assertEquals(1, playerPos.getX(), "A posição X do jogador deve ser resetada para 1 ao entrar na sala à direita.");
    }
}