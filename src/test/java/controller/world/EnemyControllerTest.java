package controller.world;

import game.Game;
import model.enums.Command;
import model.world.Room;
import model.world.World;
import model.world.elements.Position;
import model.world.elements.enemy.Enemy;
import model.world.elements.enemy.strategies.MoveStrategy;
import model.world.elements.player.PlayerCharacter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnemyControllerTest {

    @Mock
    private World worldMock;
    @Mock
    private Game gameMock;
    @Mock
    private Room roomMock;
    @Mock
    private PlayerCharacter playerMock;
    @Mock
    private Enemy enemyMock;
    @Mock
    private MoveStrategy strategyMock;

    private EnemyController controller;

    @BeforeEach
    void setUp() {
        when(worldMock.getCurrentRoom()).thenReturn(roomMock);
        when(roomMock.getEnemies()).thenReturn(List.of(enemyMock));

        // --- A CORREÇÃO ESTÁ AQUI ---
        // Usamos lenient() porque o teste de Cooldown NÃO chega a chamar o getPlayer(),
        // pois o código para antes. Sem o lenient, o Mockito lança erro de "Unnecessary Stubbing".
        lenient().when(worldMock.getPlayer()).thenReturn(playerMock);

        controller = new EnemyController(worldMock);
    }

    @Test
    void testEnemyDoesNotMoveWhenOnCooldown() {
        // Arrange
        when(enemyMock.canMove(anyLong())).thenReturn(false);

        // Act
        controller.update(gameMock, Command.NONE);

        // Assert
        verify(enemyMock, never()).getMoveStrategy();
        verify(enemyMock, never()).setPosition(any());
        verify(enemyMock, never()).setLastMovementTime(anyLong());
        // Este verify garante que o código não tentou atacar (o que precisaria do Player)
        verify(playerMock, never()).decreaseHealth(anyInt());
    }

    // --- Os outros testes mantêm-se iguais, mas precisam do canMove -> true ---

    @Test
    void testMoveEnemyToEmptySpace() {
        when(enemyMock.canMove(anyLong())).thenReturn(true); // Obrigatório
        when(enemyMock.getMoveStrategy()).thenReturn(strategyMock);

        Position enemyPos = new Position(5, 5);
        Position playerPos = new Position(10, 10);
        Position nextPos = new Position(5, 6);

        when(enemyMock.getPosition()).thenReturn(enemyPos);
        when(playerMock.getPosition()).thenReturn(playerPos);
        when(strategyMock.getNextMove(enemyPos, playerPos)).thenReturn(nextPos);
        when(roomMock.isPositionFree(nextPos.getX(), nextPos.getY())).thenReturn(true);

        controller.update(gameMock, Command.NONE);

        verify(enemyMock).setPosition(nextPos);
    }

    @Test
    void testMoveEnemyBlockedByWall() {
        when(enemyMock.canMove(anyLong())).thenReturn(true);
        when(enemyMock.getMoveStrategy()).thenReturn(strategyMock);

        Position enemyPos = new Position(5, 5);
        Position playerPos = new Position(10, 10);
        Position nextPos = new Position(5, 6);

        when(enemyMock.getPosition()).thenReturn(enemyPos);
        when(playerMock.getPosition()).thenReturn(playerPos);
        when(strategyMock.getNextMove(enemyPos, playerPos)).thenReturn(nextPos);
        when(roomMock.isPositionFree(nextPos.getX(), nextPos.getY())).thenReturn(false);

        controller.update(gameMock, Command.NONE);

        verify(enemyMock, never()).setPosition(any());
    }

    @Test
    void testAttackPlayerWithKnockback() {
        when(enemyMock.canMove(anyLong())).thenReturn(true);
        when(enemyMock.getMoveStrategy()).thenReturn(strategyMock);

        Position enemyPos = new Position(5, 5);
        Position playerPos = new Position(5, 6);

        when(enemyMock.getPosition()).thenReturn(enemyPos);
        when(playerMock.getPosition()).thenReturn(playerPos);
        when(strategyMock.getNextMove(enemyPos, playerPos)).thenReturn(playerPos);

        when(enemyMock.getDamage()).thenReturn(10);
        when(roomMock.isPositionFree(5, 7)).thenReturn(true);

        controller.update(gameMock, Command.NONE);

        verify(playerMock).decreaseHealth(10);
        verify(playerMock).setPosition(new Position(5, 7));
    }
}