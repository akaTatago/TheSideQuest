package model.world;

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
        // Defaults seguros para evitar NullPointer
        when(mockSave.getCompletedQuestTitles()).thenReturn(new ArrayList<>());
        when(mockSave.hasActiveQuest()).thenReturn(false);
        when(mockSave.getPlayerPosition()).thenReturn(new Position(0, 0));
        when(mockSave.getRoomID()).thenReturn(new Position(0, 0));
        when(mockSave.getPlayerHealth()).thenReturn(10);
        when(mockSave.getNpcQuestStates()).thenReturn(new java.util.HashMap<>());
    }

    @Test
    void testWorldInitializationNewGame() {
        // Arrange
        when(mockSave.isEmpty()).thenReturn(true);

        // Act
        // Se este teste falhar com RuntimeException, é porque falta src/test/resources/Rooms/rooms.txt
        World world = new World(3, 3, 20, 20, mockSave);
        PlayerCharacter player = world.getPlayer();

        // Assert
        // Verifica a lógica matemática do construtor
        Assertions.assertEquals(10, player.getPosition().getX());
        // Se o teu código usa 'roomHeight' (parametro): espera 10. Se usa 'this.roomHeight': espera 6.
        // Vou assumir 10 baseado no teu código anterior.
        Assertions.assertEquals(10, player.getPosition().getY());
    }

    @Test
    void testActiveQuestRestoration() {
        // Arrange
        when(mockSave.hasActiveQuest()).thenReturn(true);
        when(mockSave.isEmpty()).thenReturn(false);

        Save.ActiveQuestData data = new Save.ActiveQuestData();
        data.type = "HuntQuest";
        data.title = "Quest Teste";
        data.description = "Descricao";

        // USA O PRIMEIRO INIMIGO DISPONÍVEL NO TEU PROJETO PARA NÃO DAR ERRO
        data.target = model.world.elements.enemy.EnemyType.values()[0].name();

        data.progress = 0;

        // USA O PRIMEIRO ESTADO DISPONÍVEL NO TEU PROJETO
        data.state = model.quests.QuestState.values()[0].name();

        data.ownerNPC = "Guard";
        data.rewardItem = "Gold";
        data.rewardAmount = 10;

        when(mockSave.getActiveQuest()).thenReturn(data);

        // Act
        World world = new World(3, 3, 20, 20, mockSave);

        // Assert
        Assertions.assertNotNull(world.getPlayer().getActiveQuest());
        Assertions.assertEquals("Quest Teste", world.getPlayer().getActiveQuest().getTitle());
    }
}