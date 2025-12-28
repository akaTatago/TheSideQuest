package model.world.parsers;

import model.quests.QuestState;
import model.saves.Save;
import model.world.elements.enemy.EnemyType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static org.mockito.Mockito.when;

class NPCParserTest {

    private Save mockSave;

    @BeforeEach
    void setUp() {
        mockSave = Mockito.mock(Save.class);
        when(mockSave.getNpcQuestStates()).thenReturn(new HashMap<>());
    }

    @Test
    void testParseValidFile() throws IOException {
        String testFile = "/test_npcs.txt";

        // Verifica se criaste o ficheiro no Passo 1
        if (getClass().getResource(testFile) == null) {
            Assertions.fail("FALTA O FICHEIRO: Cria 'test_npcs.txt' em src/test/resources/");
        }

        NPCParser parser = new NPCParser(testFile, mockSave);

        // Tenta fazer parse. Se der erro de EnemyType, verifica se o ficheiro txt tem um inimigo válido
        try {
            List<NPCParser.NPCData> result = parser.parse();
            Assertions.assertEquals(3, result.size());
            Assertions.assertEquals("Bob", result.get(0).npc.getName());
            Assertions.assertEquals("Guard", result.get(1).npc.getName());
        } catch (IllegalArgumentException e) {
            Assertions.fail("Erro no Enum: O ficheiro test_npcs.txt tem um inimigo (ex: ZOMBIE) que não existe no teu código Java.");
        }
    }

    @Test
    void testParseWithSaveStateOverride() throws IOException {
        String testFile = "/test_npcs.txt";
        if (getClass().getResource(testFile) == null) return; // Salta se não houver ficheiro

        // Pega no último estado do teu Enum (ex: COMPLETED)
        QuestState estadoTeste = QuestState.values()[QuestState.values().length - 1];

        Map<String, String> savedStates = new HashMap<>();
        savedStates.put("Guard", estadoTeste.name());

        when(mockSave.getNpcQuestStates()).thenReturn(savedStates);

        NPCParser parser = new NPCParser(testFile, mockSave);
        List<NPCParser.NPCData> result = parser.parse();

        // O Guard deve ter o estado que definimos acima, e não o do ficheiro
        Assertions.assertEquals(estadoTeste, result.get(1).npc.getQuest().getCurrentState());
    }
}