package controller;

import controller.world.EnemyController;
import game.Game;
import model.world.elements.Position;
import model.world.elements.enemy.Enemy;
import model.world.elements.player.PlayerCharacter;
import model.world.elements.enemy.strategies.MoveStrategy;
import model.enums.Command;
import model.world.Room;
import model.world.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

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
        // Setup básico da hierarquia
        when(worldMock.getCurrentRoom()).thenReturn(roomMock);
        when(worldMock.getPlayer()).thenReturn(playerMock);

        // Setup do inimigo na sala
        when(roomMock.getEnemies()).thenReturn(List.of(enemyMock));
        when(enemyMock.getMoveStrategy()).thenReturn(strategyMock);

        controller = new EnemyController(worldMock);
    }

    @Test
    void testMoveEnemyToEmptySpace() {
        // Arrange
        Position enemyPos = new Position(5, 5);
        Position playerPos = new Position(10, 10);
        Position nextPos = new Position(5, 6); // Move para baixo

        when(enemyMock.getPosition()).thenReturn(enemyPos);
        when(playerMock.getPosition()).thenReturn(playerPos);

        // Estratégia diz para ir para nextPos
        when(strategyMock.getNextMove(enemyPos, playerPos)).thenReturn(nextPos);

        // Sala diz que está livre
        when(roomMock.isPositionFree(nextPos.getX(), nextPos.getY())).thenReturn(true);

        // Act
        controller.update(gameMock, Command.NONE);

        // Assert
        verify(enemyMock).setPosition(nextPos); // Moveu?
        verify(enemyMock).updateColorByHealth(); // Atualizou cor?
        verify(playerMock, never()).decreaseHealth(anyInt()); // Garante que NÃO atacou
    }

    @Test
    void testMoveEnemyBlockedByWall() {
        // Arrange
        Position enemyPos = new Position(5, 5);
        Position playerPos = new Position(10, 10);
        Position nextPos = new Position(5, 6);

        when(enemyMock.getPosition()).thenReturn(enemyPos);
        when(playerMock.getPosition()).thenReturn(playerPos);
        when(strategyMock.getNextMove(enemyPos, playerPos)).thenReturn(nextPos);

        // Sala diz que NÃO está livre (parede)
        when(roomMock.isPositionFree(nextPos.getX(), nextPos.getY())).thenReturn(false);

        // Act
        controller.update(gameMock, Command.NONE);

        // Assert
        verify(enemyMock, never()).setPosition(any()); // Não deve mover
        verify(enemyMock).updateColorByHealth(); // Ainda assim atualiza a cor (lógica do teu código)
    }

    @Test
    void testAttackPlayerWithKnockback() {
        // Arrange
        Position enemyPos = new Position(5, 5);
        Position playerPos = new Position(5, 6); // Jogador está logo abaixo

        // A estratégia diz para ir para onde o jogador está (colisão)
        when(enemyMock.getPosition()).thenReturn(enemyPos);
        when(playerMock.getPosition()).thenReturn(playerPos);
        when(strategyMock.getNextMove(enemyPos, playerPos)).thenReturn(playerPos);

        when(enemyMock.getDamage()).thenReturn(10);

        // Cálculo esperado do Knockback:
        // dx = 5 - 5 = 0
        // dy = 6 - 5 = 1
        // knockback = (5 + 0, 6 + 1) = (5, 7)
        when(roomMock.isPositionFree(5, 7)).thenReturn(true); // Espaço atrás do jogador livre

        // Act
        controller.update(gameMock, Command.NONE);

        // Assert
        verify(playerMock).decreaseHealth(10); // Recebeu dano
        verify(playerMock).setPosition(new Position(5, 7)); // Sofreu knockback
        verify(enemyMock, never()).setPosition(any()); // Inimigo não ocupa o lugar do jogador
    }

    @Test
    void testAttackPlayerKnockbackBlocked() {
        // Arrange
        Position enemyPos = new Position(5, 5);
        Position playerPos = new Position(6, 5); // Jogador à direita

        when(enemyMock.getPosition()).thenReturn(enemyPos);
        when(playerMock.getPosition()).thenReturn(playerPos);
        when(strategyMock.getNextMove(enemyPos, playerPos)).thenReturn(playerPos);

        // Cálculo Knockback: (7, 5). Mas está bloqueado (parede atrás do jogador)
        when(roomMock.isPositionFree(7, 5)).thenReturn(false);

        // Act
        controller.update(gameMock, Command.NONE);

        // Assert
        verify(playerMock).decreaseHealth(anyInt()); // Dano na mesma
        verify(playerMock, never()).setPosition(any()); // Jogador NÃO move (sem knockback)
    }

    @Test
    void testCooldownLogic() {
        // Este teste verifica o if (time - lastMovement > 750)

        // Arrange (Setup mínimo para não dar erro na execução)
        when(enemyMock.getPosition()).thenReturn(new Position(0,0));
        when(playerMock.getPosition()).thenReturn(new Position(10,10));
        when(strategyMock.getNextMove(any(), any())).thenReturn(new Position(0,0));

        // Act 1: Primeira chamada (deve executar porque lastMovement inicial é 0)
        controller.update(gameMock, Command.NONE);

        // Act 2: Chamada imediata (não deve executar)
        controller.update(gameMock, Command.NONE);

        // Assert
        // O getEnemies() é chamado no início do loop. Se for chamado apenas 1 vez,
        // significa que a segunda chamada ao update nem sequer entrou no if.
        verify(roomMock, times(1)).getEnemies();
    }
}