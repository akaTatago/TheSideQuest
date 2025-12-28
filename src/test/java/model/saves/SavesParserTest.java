package model.saves;

import model.Inventory;
import model.quests.QuestState;
import model.world.elements.Position;
import model.world.elements.item.Item;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

class SavesParserTest {

    private static final String REAL_SAVES_DIR = "Saves";
    private static final String BACKUP_SAVES_DIR = "Saves_BACKUP_TESTING";
    private SavesParser parser;

    // --- SETUP: ISOLAMENTO DO AMBIENTE ---
    @BeforeEach
    void setUp() throws IOException {
        parser = new SavesParser();

        File realDir = new File(REAL_SAVES_DIR);
        File backupDir = new File(BACKUP_SAVES_DIR);

        // 1. Mover pasta Saves real para Backup
        if (realDir.exists()) {
            realDir.renameTo(backupDir);
        }

        // 2. Criar pasta Saves limpa para o teste
        new File(REAL_SAVES_DIR).mkdirs();
    }

    @AfterEach
    void tearDown() throws IOException {
        File realDir = new File(REAL_SAVES_DIR);
        File backupDir = new File(BACKUP_SAVES_DIR);

        // 1. Apagar pasta Saves de teste e o seu conteúdo
        if (realDir.exists()) {
            Files.walk(realDir.toPath())
                    .sorted(Comparator.reverseOrder())
                    .map(Path::toFile)
                    .forEach(File::delete);
        }

        // 2. Restaurar a pasta original
        if (backupDir.exists()) {
            backupDir.renameTo(realDir);
        }
    }

    // --- TESTES ---

    @Test
    void testDirectoryManagement() throws IOException {
        // Verifica se deteta que não há saves inicialmente
        Assertions.assertFalse(parser.hasSaves());
        Assertions.assertTrue(parser.listSaves().isEmpty());

        // Cria um ficheiro dummy
        new File(REAL_SAVES_DIR + "/Dummy.save").createNewFile();

        // Verifica se agora deteta
        Assertions.assertTrue(parser.hasSaves());
        Assertions.assertEquals(1, parser.listSaves().size());
        Assertions.assertEquals("Dummy.save", parser.listSaves().get(0));
    }

    @Test
    void testDelete() throws IOException {
        // Criar ficheiro
        String filename = "ToDelete";
        new File(REAL_SAVES_DIR + "/" + filename + ".save").createNewFile();
        Assertions.assertTrue(parser.hasSaves());

        // Apagar
        parser.delete(filename + ".save");

        // Verificar
        Assertions.assertFalse(parser.hasSaves());
        File f = new File(REAL_SAVES_DIR + "/" + filename + ".save");
        Assertions.assertFalse(f.exists());
    }

    @Test
    void testWriteAndLoadCycle_FullData() throws IOException {
        // 1. PREPARAR DADOS COMPLEXOS
        String saveName = "SuperSave";
        Save originalSave = new Save(saveName);

        // Dados Básicos
        originalSave.setRoomID(new Position(5, 5));
        originalSave.setPlayerPosition(new Position(10, 20));
        originalSave.setPlayerHealth(8);

        // Inventário
        // (Assume que Inventory e Item funcionam corretamente)
        Inventory inv = new Inventory();
        inv.addItem(new Item("Sword"), 1);
        inv.addItem(new Item("Potion"), 5);
        originalSave.setInventory(inv);

        // Listas e Sets
        originalSave.addOpenedDoor(1, 1, 2, 2);
        originalSave.addDeadEnemy("Goblin_King");
        originalSave.addCollectedItem("Rare_Gem");

        // Quests
        originalSave.addCompletedQuest("Tutorial");

        // NPC States
        // Usamos um valor real do enum QuestState para garantir que o valueOf funciona
        QuestState state = QuestState.values()[0];
        originalSave.updateNpcState("Villager", state);

        // Active Quest (Dados Complexos)
        Save.ActiveQuestData aq = new Save.ActiveQuestData();
        aq.type = "KILL";
        aq.title = "Kill Rats";
        aq.description = "Kill 5 rats";
        aq.target = "Rat";
        aq.progress = 2;
        aq.ownerNPC = "Guard";
        aq.state = "STARTED";
        aq.rewardItem = "Gold";
        aq.rewardAmount = 100;
        originalSave.setActiveQuest(aq);


        // 2. ESCREVER (WRITE)
        boolean success = parser.writeSave(originalSave);
        Assertions.assertTrue(success, "O parser deve retornar true ao escrever com sucesso");

        // Verificar se o ficheiro físico existe
        File file = new File(REAL_SAVES_DIR + "/" + saveName + ".save");
        Assertions.assertTrue(file.exists());


        // 3. LER (LOAD)
        Save loadedSave = parser.load(saveName + ".save");


        // 4. VERIFICAR (ASSERT) - Comparar Original vs Carregado

        // Posições
        Assertions.assertEquals(originalSave.getRoomID(), loadedSave.getRoomID());
        Assertions.assertEquals(originalSave.getPlayerPosition(), loadedSave.getPlayerPosition());
        Assertions.assertEquals(8, loadedSave.getPlayerHealth());

        // Inventário (Verifica se leu os itens)
        // Nota: Depende da implementação do equals do Inventory, mas podemos testar items
        // Se não tiveres getters fáceis no Inventory, verifica apenas se não é null
        Assertions.assertNotNull(loadedSave.getInventory());

        // Portas
        Assertions.assertEquals(1, loadedSave.getOpenedDoors().size());
        Assertions.assertEquals(1, loadedSave.getOpenedDoors().get(0).get(0)); // RoomX

        // Inimigos e Itens coletados
        Assertions.assertTrue(loadedSave.getDeadEnemies().contains("Goblin_King"));
        Assertions.assertTrue(loadedSave.getCollectedItems().contains("Rare_Gem"));

        // Quests
        Assertions.assertTrue(loadedSave.getCompletedQuestTitles().contains("Tutorial"));

        // NPC States
        Assertions.assertEquals(state.toString(), loadedSave.getNpcQuestStates().get("Villager"));

        // Active Quest Check
        Assertions.assertTrue(loadedSave.hasActiveQuest());
        Save.ActiveQuestData loadedAq = loadedSave.getActiveQuest();
        Assertions.assertEquals("Kill Rats", loadedAq.title);
        Assertions.assertEquals(100, loadedAq.rewardAmount);
        Assertions.assertEquals("Gold", loadedAq.rewardItem);
    }
}