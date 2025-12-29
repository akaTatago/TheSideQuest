package model.world.parsers;

import com.googlecode.lanterna.TextColor;
import model.saves.Save;
import model.world.Room;
import model.world.elements.Position;
import model.world.elements.Sprite;
import model.world.elements.npc.NPC;
import model.quests.*;
import model.world.elements.enemy.EnemyType;
import model.world.elements.item.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class NPCParserTest {

    private NPCParser parser;
    private Save save;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);

        // Mock de save
        save = new Save("test");
        save.getNpcQuestStates().put("quest_npc", "IN_PROGRESS");
        save.getNpcQuestStates().put("huntquest_npc", "COMPLETED");

        parser = new NPCParser("/NPCs/npcs-tests.txt", save);
    }

    @Test
    void parse_shouldCreateNPCWithoutQuest() throws IOException {
        List<NPCParser.NPCData> npcList = parser.parse();
        NPCParser.NPCData npcData = npcList.stream()
                .filter(n -> n.npc.getName().equals("noquest_npc"))
                .findFirst()
                .orElseThrow();

        assertEquals(new Position(2, 1), npcData.roomID);
        assertEquals("noquest_npc", npcData.npc.getName());
        assertEquals("A", npcData.npc.getSprite().getSymbol());
        assertEquals(new TextColor.RGB(255, 0, 0), npcData.npc.getSprite().getColor());
        assertNull(npcData.npc.getQuest());
    }

    @Test
    void parse_shouldCreateQuestNPCWithReward() throws IOException {
        List<NPCParser.NPCData> npcList = parser.parse();
        NPCParser.NPCData npcData = npcList.stream()
                .filter(n -> n.npc.getName().equals("quest_npc"))
                .findFirst()
                .orElseThrow();

        Quest quest = npcData.npc.getQuest();
        assertNotNull(quest);
        assertEquals("TITLE", quest.getTitle());
        assertEquals("DESCRIPTION", quest.getDescription());
        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
        assertTrue(quest.hasReward());

        Reward reward = quest.getReward();
        assertNotNull(reward);
        assertEquals("anitem", reward.getItem().getName());
        assertEquals(3, reward.getAmount());
    }

    @Test
    void parse_shouldCreateQuestNPCWithoutReward() throws IOException {
        List<NPCParser.NPCData> npcList = parser.parse();
        NPCParser.NPCData npcData = npcList.stream()
                .filter(n -> n.npc.getName().equals("quest_npc_noreward"))
                .findFirst()
                .orElseThrow();

        Quest quest = npcData.npc.getQuest();
        assertNotNull(quest);
        assertEquals("TITLE", quest.getTitle());
        assertEquals("DESCRIPTION", quest.getDescription());
        assertEquals("quest_npc_noreward", quest.getOwnerName());
        assertNull(quest.getReward());
    }

    @Test
    void parse_shouldCreateHuntQuestNPC() throws IOException {
        List<NPCParser.NPCData> npcList = parser.parse();
        NPCParser.NPCData npcData = npcList.stream()
                .filter(n -> n.npc.getName().equals("huntquest_npc"))
                .findFirst()
                .orElseThrow();

        Quest quest = npcData.npc.getQuest();
        assertNotNull(quest);
        assertTrue(quest instanceof HuntQuest);

        HuntQuest hunt = (HuntQuest) quest;
        assertEquals(EnemyType.ZOMBIE, hunt.getEnemyType());
        assertEquals(3, hunt.getAmountLeft());
        assertEquals("Kill 3 zombies", hunt.getTitle());
        assertEquals("Kill 3 zombies in the room bellow", hunt.getDescription());
    }

    @Test
    void parse_shouldCreateFindQuestNPC() throws IOException {
        List<NPCParser.NPCData> npcList = parser.parse();
        NPCParser.NPCData npcData = npcList.stream()
                .filter(n -> n.npc.getName().equals("findquest_npc"))
                .findFirst()
                .orElseThrow();

        Quest quest = npcData.npc.getQuest();
        assertNotNull(quest);
        assertTrue(quest instanceof FindQuest);

        FindQuest find = (FindQuest) quest;
        assertEquals("coin", find.getItem().getName());
        assertEquals(5, find.getAmountLeft());
        assertEquals("Collect 5 coins", find.getTitle());
        assertEquals("Get 5 of the coins scattered around the world", find.getDescription());
    }

    @Test
    void parse_shouldSetQuestStateFromSave() throws IOException {
        List<NPCParser.NPCData> npcList = parser.parse();

        NPCParser.NPCData npcData = npcList.stream()
                .filter(n -> n.npc.getName().equals("quest_npc"))
                .findFirst()
                .orElseThrow();

        Quest quest = npcData.npc.getQuest();
        assertEquals(QuestState.IN_PROGRESS, quest.getCurrentState());
    }

    @Mock
    private Save saveMock;

    @Test
    void forceReadingError() throws IOException {
        MockitoAnnotations.openMocks(this);
        when(saveMock.getCollectedItems()).thenReturn(new HashSet<>());
        when(saveMock.getDeadEnemies()).thenReturn(new HashSet<>());
        when(saveMock.getOpenedDoors()).thenReturn(new ArrayList<>());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            new NPCParser("/NPCs/nonexintentfile.txt", saveMock);
        });

        assertEquals("READING FILE ERROR", exception.getMessage());
    }

    @Test
    void stringToQuestState_shouldReturnCorrectEnum() throws Exception {
        Method method = NPCParser.class.getDeclaredMethod("stringToQuestState", String.class);
        method.setAccessible(true);

        assertEquals(QuestState.UNASSIGNED, method.invoke(parser, "UNASSIGNED"));
        assertEquals(QuestState.IN_PROGRESS, method.invoke(parser, "IN_PROGRESS"));
        assertEquals(QuestState.CLAIM_REWARD, method.invoke(parser, "CLAIM_REWARD"));
        assertEquals(QuestState.TALK_TO_NPC, method.invoke(parser, "TALK_TO_NPC"));
        assertEquals(QuestState.COMPLETED, method.invoke(parser, "COMPLETED"));

        assertEquals(QuestState.UNASSIGNED, method.invoke(parser, "INVALID_STATE_123"));
    }

    @Test
    void stringToEnemyType_shouldReturnCorrectEnum() throws Exception {
        Method method = NPCParser.class.getDeclaredMethod("stringToEnemyType", String.class);
        method.setAccessible(true);

        assertEquals(EnemyType.ZOMBIE, method.invoke(parser, "ZOMBIE"));
        assertEquals(EnemyType.SCOUT, method.invoke(parser, "SCOUT"));

        assertEquals(EnemyType.ZOMBIE, method.invoke(parser, "INVALID_TYPE_321"));
    }
}