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


    @BeforeEach
    void setUp() throws IOException {
        parser = new SavesParser();

        File realDir = new File(REAL_SAVES_DIR);
        File backupDir = new File(BACKUP_SAVES_DIR);


        if (realDir.exists()) {
            realDir.renameTo(backupDir);
        }


        new File(REAL_SAVES_DIR).mkdirs();
    }

    @AfterEach
    void tearDown() throws IOException {
        File realDir = new File(REAL_SAVES_DIR);
        File backupDir = new File(BACKUP_SAVES_DIR);

        if (realDir.exists()) {
            Files.walk(realDir.toPath())
                    .sorted(Comparator.reverseOrder())
                    .map(Path::toFile)
                    .forEach(File::delete);
        }

        if (backupDir.exists()) {
            backupDir.renameTo(realDir);
        }
    }



    @Test
    void testDirectoryManagement() throws IOException {

        Assertions.assertFalse(parser.hasSaves());
        Assertions.assertTrue(parser.listSaves().isEmpty());

        new File(REAL_SAVES_DIR + "/Dummy.save").createNewFile();


        Assertions.assertTrue(parser.hasSaves());
        Assertions.assertEquals(1, parser.listSaves().size());
        Assertions.assertEquals("Dummy.save", parser.listSaves().get(0));
    }

    @Test
    void testDelete() throws IOException {

        String filename = "ToDelete";
        new File(REAL_SAVES_DIR + "/" + filename + ".save").createNewFile();
        Assertions.assertTrue(parser.hasSaves());


        parser.delete(filename + ".save");


        Assertions.assertFalse(parser.hasSaves());
        File f = new File(REAL_SAVES_DIR + "/" + filename + ".save");
        Assertions.assertFalse(f.exists());
    }

    @Test
    void testWriteAndLoadCycle_FullData() throws IOException {

        String saveName = "SuperSave";
        Save originalSave = new Save(saveName);

        originalSave.setRoomID(new Position(5, 5));
        originalSave.setPlayerPosition(new Position(10, 20));
        originalSave.setPlayerHealth(8);

        Inventory inv = new Inventory();
        inv.addItem(new Item("Sword"), 1);
        inv.addItem(new Item("Potion"), 5);
        originalSave.setInventory(inv);

        originalSave.addOpenedDoor(1, 1, 2, 2);
        originalSave.addDeadEnemy("Goblin_King");
        originalSave.addCollectedItem("Rare_Gem");


        originalSave.addCompletedQuest("Tutorial");

        QuestState state = QuestState.values()[0];
        originalSave.updateNpcState("Villager", state);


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


        boolean success = parser.writeSave(originalSave);
        Assertions.assertTrue(success, "O parser deve retornar true ao escrever com sucesso");

        File file = new File(REAL_SAVES_DIR + "/" + saveName + ".save");
        Assertions.assertTrue(file.exists());

        Save loadedSave = parser.load(saveName + ".save");



        Assertions.assertEquals(originalSave.getRoomID(), loadedSave.getRoomID());
        Assertions.assertEquals(originalSave.getPlayerPosition(), loadedSave.getPlayerPosition());
        Assertions.assertEquals(8, loadedSave.getPlayerHealth());


        Assertions.assertNotNull(loadedSave.getInventory());


        Assertions.assertEquals(1, loadedSave.getOpenedDoors().size());
        Assertions.assertEquals(1, loadedSave.getOpenedDoors().get(0).get(0)); // RoomX


        Assertions.assertTrue(loadedSave.getDeadEnemies().contains("Goblin_King"));
        Assertions.assertTrue(loadedSave.getCollectedItems().contains("Rare_Gem"));

        Assertions.assertTrue(loadedSave.getCompletedQuestTitles().contains("Tutorial"));

        Assertions.assertEquals(state.toString(), loadedSave.getNpcQuestStates().get("Villager"));


        Assertions.assertTrue(loadedSave.hasActiveQuest());
        Save.ActiveQuestData loadedAq = loadedSave.getActiveQuest();
        Assertions.assertEquals("Kill Rats", loadedAq.title);
        Assertions.assertEquals(100, loadedAq.rewardAmount);
        Assertions.assertEquals("Gold", loadedAq.rewardItem);
    }
}