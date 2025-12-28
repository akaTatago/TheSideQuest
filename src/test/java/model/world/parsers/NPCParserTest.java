package model.world.parsers;

import model.saves.Save;
import model.world.elements.Position;
import model.world.elements.npc.NPC;
import model.quests.FindQuest;
import model.quests.HuntQuest;
import model.quests.QuestState;
import model.world.elements.enemy.EnemyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NPCParserTest {
    private NPCParser parser;

    @Mock
    private Save saveMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(saveMock.getNpcQuestStates()).thenReturn(new HashMap<>());
    }

    @Test
    void testParseNpcsFromSpecificFolder() throws IOException {
        // Caminho atualizado para a pasta src/test/resources/NPCs/
        parser = new NPCParser("/NPCs/npcs.txt", saveMock);

        List<NPCParser.NPCData> result = parser.parse();

        // Validar o primeiro NPC (hunt_npc)
        NPCParser.NPCData huntData = result.get(0);
        assertEquals("hunt_npc", huntData.npc.getName());
        assertEquals(new Position(2, 1), huntData.roomID);
        assertTrue(huntData.npc.getQuest() instanceof HuntQuest);

        HuntQuest hq = (HuntQuest) huntData.npc.getQuest();
        assertEquals(EnemyType.ZOMBIE, hq.getEnemyType());
        assertEquals(3, hq.getAmountLeft());

        // Validar o segundo NPC (collect_npc)
        NPCParser.NPCData collectData = result.get(1);
        assertEquals("collect_npc", collectData.npc.getName());
        assertTrue(collectData.npc.getQuest() instanceof FindQuest);

        FindQuest fq = (FindQuest) collectData.npc.getQuest();
        assertEquals("coin", fq.getItem().getName());
        assertEquals(5, fq.getAmountLeft());
    }

    @Test
    void testSavedStatesWithOriginalFile() throws IOException {
        HashMap<String, String> savedStates = new HashMap<>();
        savedStates.put("hunt_npc", "IN_PROGRESS");

        when(saveMock.getNpcQuestStates()).thenReturn(savedStates);

        parser = new NPCParser("/NPCs/npcs.txt", saveMock);
        List<NPCParser.NPCData> result = parser.parse();

        assertEquals(QuestState.IN_PROGRESS, result.get(0).npc.getQuest().getCurrentState());
    }
}