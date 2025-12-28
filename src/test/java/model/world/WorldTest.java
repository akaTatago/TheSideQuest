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

        when(mockSave.getCompletedQuestTitles()).thenReturn(new ArrayList<>());
        when(mockSave.hasActiveQuest()).thenReturn(false);
        when(mockSave.getPlayerPosition()).thenReturn(new Position(0, 0));
        when(mockSave.getRoomID()).thenReturn(new Position(0, 0));
        when(mockSave.getPlayerHealth()).thenReturn(10);
        when(mockSave.getNpcQuestStates()).thenReturn(new java.util.HashMap<>());
    }

    @Test
    void testWorldInitializationNewGame() {

        when(mockSave.isEmpty()).thenReturn(true);


        World world = new World(3, 3, 20, 20, mockSave);
        PlayerCharacter player = world.getPlayer();


        Assertions.assertEquals(10, player.getPosition().getX());

        Assertions.assertEquals(10, player.getPosition().getY());
    }

    @Test
    void testActiveQuestRestoration() {

        when(mockSave.hasActiveQuest()).thenReturn(true);
        when(mockSave.isEmpty()).thenReturn(false);

        Save.ActiveQuestData data = new Save.ActiveQuestData();
        data.type = "HuntQuest";
        data.title = "Quest Teste";
        data.description = "Descricao";


        data.target = model.world.elements.enemy.EnemyType.values()[0].name();

        data.progress = 0;


        data.state = model.quests.QuestState.values()[0].name();

        data.ownerNPC = "Guard";
        data.rewardItem = "Gold";
        data.rewardAmount = 10;

        when(mockSave.getActiveQuest()).thenReturn(data);


        World world = new World(3, 3, 20, 20, mockSave);

        Assertions.assertNotNull(world.getPlayer().getActiveQuest());
        Assertions.assertEquals("Quest Teste", world.getPlayer().getActiveQuest().getTitle());
    }
}