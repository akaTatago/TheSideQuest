package controller.world;

import game.Game;
import model.Inventory;
import model.enums.Command;
import model.enums.Direction;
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
import java.util.Arrays;
import java.util.List;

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

        // Configurações para evitar NullPointer no update
        when(playerMock.getInventory()).thenReturn(invMock);
        when(invMock.isEmpty()).thenReturn(true);
        when(saveMock.getInventory()).thenReturn(invMock);
        when(roomMock.getRoomID()).thenReturn(new Position(0,0));
        when(roomMock.getWidth()).thenReturn(20);
        when(roomMock.getHeight()).thenReturn(20);
        when(roomMock.getEnemies()).thenReturn(new ArrayList<>());

        when(playerMock.getPosition()).thenReturn(new Position(10, 10));
        when(playerMock.getHealth()).thenReturn(10);

        controller = new WorldController(worldMock);
    }

    @Test
    void testGameOverState() {
        when(playerMock.getHealth()).thenReturn(0);
        controller.update(gameMock, Command.NONE);
        verify(gameMock).setState(any(GameOverState.class));
    }

    @Test
    void testPauseState() {
        controller.update(gameMock, Command.PAUSE);
        verify(gameMock).setState(any(PauseMenuState.class));
    }

    @Test
    void testAttackHitsEnemy() {
        Position enemyPos = new Position(11, 10); // Lado direito do player

        // 1. Mock do Ataque - O segredo está no getAffectedPositions!
        SwordAttack attack = mock(SwordAttack.class);
        when(attack.isActive()).thenReturn(true);
        when(attack.hasHit()).thenReturn(false);
        when(attack.getDamage()).thenReturn(5);
        // O WorldController verifica se a posição do inimigo está NESTA lista:
        when(attack.getAffectedPositions()).thenReturn(Arrays.asList(enemyPos));

        // 2. Mock do Inimigo
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(enemyPos);
        when(enemy.getHealth()).thenReturn(10);

        // 3. Setup do Mundo
        List<Enemy> enemies = new ArrayList<>(Arrays.asList(enemy));
        when(roomMock.getEnemies()).thenReturn(enemies);
        when(worldMock.getCurrentAttack()).thenReturn(attack);
        when(roomMock.isPositionFree(anyInt(), anyInt())).thenReturn(true);

        controller.update(gameMock, Command.NONE);

        // Verificações
        verify(enemy).decreaseHealth(5);
        verify(attack).setHasHit(true);
        verify(enemy).setPosition(any(Position.class)); // Knockback
    }

    @Test
    void testAttackKillsEnemy() {
        Position enemyPos = new Position(11, 10);

        SwordAttack attack = mock(SwordAttack.class);
        when(attack.isActive()).thenReturn(true);
        when(attack.getAffectedPositions()).thenReturn(Arrays.asList(enemyPos));

        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(enemyPos);
        when(enemy.getSpawnPosition()).thenReturn(new Position(11, 10));
        when(enemy.getHealth()).thenReturn(0); // Já retorna 0 após o decreaseHealth
        when(enemy.getDropChance()).thenReturn(0.0);

        List<Enemy> enemies = new ArrayList<>(Arrays.asList(enemy));
        when(roomMock.getEnemies()).thenReturn(enemies);
        when(worldMock.getCurrentAttack()).thenReturn(attack);
        when(roomMock.isPositionFree(anyInt(), anyInt())).thenReturn(true);

        controller.update(gameMock, Command.NONE);

        // O inimigo deve ser removido da lista
        assert(enemies.isEmpty());
        verify(saveMock).addDeadEnemy(anyString());
    }
}