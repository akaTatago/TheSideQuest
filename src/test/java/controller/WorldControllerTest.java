package controller;

import controller.world.WorldController;
import game.Game;
import model.world.elements.Position;
import model.world.elements.player.PlayerCharacter;
import model.world.elements.player.SwordAttack;
import model.world.elements.enemy.Enemy;
import model.enums.Command;
import model.enums.Direction;
import model.inventory.Inventory;
import model.saves.Save;
import model.world.Room;
import model.world.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import states.menus.GameOverState;
import states.menus.PauseMenuState;
import states.menus.QuestsLogState;
import states.menus.SeeingInventoryState;
import states.saves.SaveBeforeCloseState;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

class WorldControllerTest {

    private WorldController controller;

    @Mock private Game gameMock;
    @Mock private World worldMock;
    @Mock private Save saveMock;
    @Mock private PlayerCharacter playerMock;
    @Mock private Inventory inventoryMock;
    @Mock private Room roomMock;
    @Mock private Inventory playerInventoryMock;

    @Mock private Inventory saveInventoryMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // --- 1. CONFIGURAÇÃO CRÍTICA DO INVENTÁRIO ---
        // O WorldController verifica se os inventários estão vazios no update().
        // Temos de garantir que devolvem booleans válidos e que os tipos batem certo.
        when(saveInventoryMock.isEmpty()).thenReturn(true);
        when(saveMock.getInventory()).thenReturn(saveInventoryMock);

        when(playerInventoryMock.isEmpty()).thenReturn(true);
        when(playerMock.getInventory()).thenReturn(playerInventoryMock);

        when(gameMock.getSave()).thenReturn(saveMock);

        // --- 2. CONFIGURAÇÃO DO PLAYER ---
        when(worldMock.getPlayer()).thenReturn(playerMock);
        // Colocamos o Player longe (0,0) para evitar colisões acidentais com Inimigos (5,5)
        // causadas pelo EnemyController interno.
        when(playerMock.getPosition()).thenReturn(new Position(0, 0));
        when(playerMock.getHealth()).thenReturn(10);
        when(playerMock.getFacing()).thenReturn(Direction.DOWN);

        // --- 3. CONFIGURAÇÃO DO MUNDO/SALA ---
        when(worldMock.getCurrentRoom()).thenReturn(roomMock);
        when(roomMock.getWidth()).thenReturn(20);
        when(roomMock.getHeight()).thenReturn(20);
        when(roomMock.getRoomID()).thenReturn(new Position(0, 0));
        when(roomMock.getEnemies()).thenReturn(new ArrayList<>()); // Lista vazia por defeito

        controller = new WorldController(worldMock);
    }

    @Test
    void testGameOverState() {
        // Cenário: Player morreu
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
    void testOpenInventoryState() {
        controller.update(gameMock, Command.INVENTORY);
        verify(gameMock).setState(any(SeeingInventoryState.class));
    }

    @Test
    void testOpenQuestsState() {
        controller.update(gameMock, Command.QUESTS);
        verify(gameMock).setState(any(QuestsLogState.class));
    }

    @Test
    void testCloseGame() {
        controller.update(gameMock, Command.CLOSE_GAME);
        verify(gameMock).setState(any(SaveBeforeCloseState.class));
    }

    // --- Testes de Transição de Sala ---

    @Test
    void testRoomTransitionLeft() {
        // Cenário: Jogador vai para além da margem esquerda (X < 0)
        Position playerPos = new Position(-1, 10);
        when(playerMock.getPosition()).thenReturn(playerPos);

        controller.update(gameMock, Command.LEFT);

        // Verifica se muda de sala para a esquerda (-1, 0)
        verify(worldMock).changeRoom(-1, 0);

        // Verifica se a posição X do jogador é ajustada para o lado direito da nova sala
        // Room Width é 20, logo 20 - 2 = 18
        assert(playerPos.getX() == 18);

        // Verifica se guarda o novo ID da sala
        verify(saveMock).setRoomID(any(Position.class));
    }

    @Test
    void testRoomTransitionRight() {
        // Cenário: Jogador vai para além da margem direita (X >= 20-1)
        Position playerPos = new Position(19, 10);
        when(playerMock.getPosition()).thenReturn(playerPos);

        controller.update(gameMock, Command.RIGHT);

        verify(worldMock).changeRoom(1, 0);
        // Verifica se ajusta para o lado esquerdo (1)
        assert(playerPos.getX() == 1);
    }

    @Test
    void testRoomTransitionUp() {
        // Cenário: Jogador vai para cima (Y < 0)
        Position playerPos = new Position(10, -1);
        when(playerMock.getPosition()).thenReturn(playerPos);

        controller.update(gameMock, Command.UP);

        verify(worldMock).changeRoom(0, -1);
        // Room Height 20 -> 20 - 2 = 18
        assert(playerPos.getY() == 18);
    }

    @Test
    void testRoomTransitionDown() {
        // Cenário: Jogador vai para baixo (Y >= 19)
        Position playerPos = new Position(10, 19);
        when(playerMock.getPosition()).thenReturn(playerPos);

        controller.update(gameMock, Command.DOWN);

        verify(worldMock).changeRoom(0, 1);
        assert(playerPos.getY() == 1);
    }

    // --- Testes de Ataque e Inimigos ---

    @Test
    void testAttackDecreasesDuration() {
        // Cenário: Existe um ataque ativo
        SwordAttack attack = mock(SwordAttack.class);
        when(attack.isActive()).thenReturn(true);
        when(worldMock.getCurrentAttack()).thenReturn(attack);

        controller.update(gameMock, Command.NONE);

        verify(attack).decreaseDuration();
        // Como ainda está ativo, não deve ser removido
        verify(worldMock, never()).setAttack(null);
    }

    @Test
    void testAttackEnds() {
        // Cenário: Ataque termina duração
        SwordAttack attack = mock(SwordAttack.class);
        when(worldMock.getCurrentAttack()).thenReturn(attack);

        // CONFIGURAÇÃO CRUCIAL:
        // 1ª chamada -> true (ativo, diminui duração)
        // 2ª chamada -> false (acabou, deve ser removido)
        when(attack.isActive()).thenReturn(true, false);

        // Primeira atualização (Active = true)
        controller.update(gameMock, Command.NONE);
        verify(attack).decreaseDuration();
        verify(worldMock, never()).setAttack(null); // Ainda não deve remover

        // Segunda atualização (Active = false)
        controller.update(gameMock, Command.NONE);

        // Agora sim, deve remover
        verify(worldMock).setAttack(null);
    }

    @Test
    void testAttackHitsEnemy() {
        // Cenário: Ataque na posição (5,5) e Inimigo na posição (5,5)
        Position interactionPos = new Position(5, 5);

        // 1. Mock do Ataque
        SwordAttack attack = mock(SwordAttack.class);
        when(attack.getPosition()).thenReturn(interactionPos);
        when(attack.isActive()).thenReturn(true);
        when(attack.getDamage()).thenReturn(5);
        when(attack.hasHit()).thenReturn(false);

        // 2. Mock do Inimigo
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(interactionPos);
        when(enemy.getHealth()).thenReturn(20); // Vida suficiente para sobreviver

        // 3. Preparar a Sala
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(enemy);
        when(roomMock.getEnemies()).thenReturn(enemies);
        when(worldMock.getCurrentAttack()).thenReturn(attack);

        // 4. Permitir Knockback
        // O ataque vai empurrar o inimigo. Temos de dizer que a posição destino está livre.
        when(roomMock.isPositionFree(anyInt(), anyInt())).thenReturn(true);

        // 5. EXECUTAR com Command.NONE
        // Usamos NONE para que o PlayerController não tente mover o boneco nem criar novos ataques.
        controller.update(gameMock, Command.NONE);

        // 6. VERIFICAÇÕES
        verify(enemy).decreaseHealth(5);     // Recebeu dano?
        verify(attack).setHasHit(true);      // Ataque contou como hit?
        verify(enemy).setPosition(any(Position.class)); // Sofreu knockback?
    }

    @Test
    void testAttackKillsEnemy() {
        // Cenário: Ataque letal na posição (5,5)
        Position interactionPos = new Position(5, 5);

        // 1. Mock do Ataque
        SwordAttack attack = mock(SwordAttack.class);
        when(attack.getPosition()).thenReturn(interactionPos);
        when(attack.isActive()).thenReturn(true);
        when(attack.hasHit()).thenReturn(false);
        when(attack.getDamage()).thenReturn(50); // Muito dano

        // 2. Mock do Inimigo (Vai Morrer)
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(interactionPos);

        // Simular Morte:
        // O controller chama decreaseHealth(), depois verifica getHealth().
        // Como é um mock, decreaseHealth não faz nada. Temos de forçar getHealth a devolver 0.
        when(enemy.getHealth()).thenReturn(0);

        // IMPORTANTE: Evitar NullPointer na lógica de drop de itens
        when(enemy.getDropChance()).thenReturn(0.0);

        // 3. Preparar Sala
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(enemy);
        when(roomMock.getEnemies()).thenReturn(enemies);
        when(worldMock.getCurrentAttack()).thenReturn(attack);
        when(roomMock.isPositionFree(anyInt(), anyInt())).thenReturn(true); // Knockback antes de morrer

        // 4. EXECUTAR
        controller.update(gameMock, Command.NONE);

        // 5. VERIFICAR
        // A lista de inimigos deve estar vazia (inimigo removido)
        assert(enemies.isEmpty());
    }
}