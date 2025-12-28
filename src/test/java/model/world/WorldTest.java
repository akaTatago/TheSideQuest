package model.world;

import model.quests.Quest;
import model.saves.Save;
import model.world.elements.Position;
import model.world.elements.player.PlayerCharacter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;

import static org.mockito.Mockito.when;

class WorldTest {

    private Save mockSave;

    @BeforeEach
    void setUp() {
        mockSave = Mockito.mock(Save.class);

        // --- Configuração Padrão (Safe Defaults) ---
        // Evita NullPointerExceptions se o World chamar algo que não esperamos
        when(mockSave.getCompletedQuestTitles()).thenReturn(new ArrayList<>());
        when(mockSave.hasActiveQuest()).thenReturn(false);
        when(mockSave.getPlayerPosition()).thenReturn(new Position(0, 0));
        when(mockSave.getRoomID()).thenReturn(new Position(0, 0));
        when(mockSave.getPlayerHealth()).thenReturn(10); // Valor seguro para vida
    }

    @Test
    void testWorldInitializationNewGame() {
        // Arrange: Simula um Jogo Novo
        when(mockSave.isEmpty()).thenReturn(true);

        // Act
        // World(width, height, roomWidth, roomHeight, save)
        // roomHeight passado é 20
        World world = new World(3, 3, 20, 20, mockSave);
        PlayerCharacter player = world.getPlayer();

        // Assert
        // X = roomWidth / 2 = 20 / 2 = 10
        Assertions.assertEquals(10, player.getPosition().getX());

        // Y = roomHeight / 2 = 20 / 2 = 10
        // (O World usa o parâmetro do construtor para este cálculo, não o atributo ajustado)
        Assertions.assertEquals(10, player.getPosition().getY());

        // Deve começar na sala 0,0
        Assertions.assertEquals(0, world.getCurrentRoom().getRoomID().getX());
        Assertions.assertEquals(0, world.getCurrentRoom().getRoomID().getY());
    }

    @Test
    void testWorldInitializationLoadedGame() {
        // Arrange: Simula um jogo carregado (Load Game)
        when(mockSave.isEmpty()).thenReturn(false);

        // Define dados específicos do Save
        when(mockSave.getPlayerPosition()).thenReturn(new Position(5, 5));
        when(mockSave.getPlayerHealth()).thenReturn(5); // Vida a meio
        when(mockSave.getRoomID()).thenReturn(new Position(1, 1)); // Sala (1,1)

        // Act
        World world = new World(3, 3, 20, 20, mockSave);
        PlayerCharacter player = world.getPlayer();

        // Assert
        // Posição carregada do save
        Assertions.assertEquals(5, player.getPosition().getX());
        Assertions.assertEquals(5, player.getPosition().getY());

        // Vida carregada do save
        Assertions.assertEquals(5, player.getHealth());

        // Sala carregada do save
        Assertions.assertEquals(1, world.getCurrentRoom().getRoomID().getX());
        Assertions.assertEquals(1, world.getCurrentRoom().getRoomID().getY());
    }

    @Test
    void testActiveQuestRestoration_HuntQuest() {
        // Arrange
        when(mockSave.hasActiveQuest()).thenReturn(true);
        when(mockSave.isEmpty()).thenReturn(false);
        when(mockSave.getPlayerPosition()).thenReturn(new Position(5, 5));
        when(mockSave.getPlayerHealth()).thenReturn(10);
        when(mockSave.getRoomID()).thenReturn(new Position(0, 0));

        Save.ActiveQuestData data = new Save.ActiveQuestData();
        data.type = "HuntQuest";
        data.title = "Caçar Esqueletos";
        data.description = "Matar 5 inimigos";

        // --- CORREÇÃO 1: INIMIGO ---
        // Usa o primeiro tipo de inimigo que existir no teu código
        data.target = model.world.elements.enemy.EnemyType.values()[0].name();

        data.progress = 2;

        // --- CORREÇÃO 2: ESTADO DA QUEST (O erro estava aqui) ---
        // Em vez de "STARTED", usamos o primeiro estado que existir no teu Enum QuestState.
        // Assim funciona quer se chame STARTED, ACTIVE ou IN_PROGRESS.
        data.state = model.quests.QuestState.values()[0].name();

        data.ownerNPC = "Guard";
        data.rewardItem = "Gold";
        data.rewardAmount = 50;

        when(mockSave.getActiveQuest()).thenReturn(data);

        // Act
        World world = new World(3, 3, 20, 20, mockSave);
        PlayerCharacter player = world.getPlayer();

        // Assert
        Assertions.assertNotNull(player.getActiveQuest(), "A quest ativa devia ter sido carregada");
        Assertions.assertEquals("Caçar Esqueletos", player.getActiveQuest().getTitle());
        Assertions.assertEquals("Guard", player.getActiveQuest().getOwnerName());
    }
}