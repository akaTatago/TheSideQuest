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
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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

        assertFalse(parser.hasSaves());
        assertTrue(parser.listSaves().isEmpty());

        new File(REAL_SAVES_DIR + "/Dummy.save").createNewFile();


        assertTrue(parser.hasSaves());
        assertEquals(1, parser.listSaves().size());
        assertEquals("Dummy.save", parser.listSaves().get(0));
    }

    @Test
    void testIgnoresNonSaveFiles() throws IOException {
        parser.listSaves(); // Force makeSavesDir()

        Files.createFile(Paths.get(REAL_SAVES_DIR, "a.txt"));
        Files.createFile(Paths.get(REAL_SAVES_DIR, "b"));
        Files.createFile(Paths.get(REAL_SAVES_DIR, "c.save.idk"));
        Files.createFile(Paths.get(REAL_SAVES_DIR, "valid.save"));

        List<String> saves = parser.listSaves();

        assertEquals(1, saves.size());
        assertEquals("valid.save", saves.getFirst());
        assertTrue(parser.hasSaves());
    }

    @Test
    void testIgnoresDirectoriesInsideSaves() throws IOException {
        parser.listSaves(); // Force makeSavesDir()

        Files.createDirectory(Paths.get(REAL_SAVES_DIR, "SomeFolder"));
        Files.createDirectory(Paths.get(REAL_SAVES_DIR, "Fake.save"));

        Files.createFile(Paths.get(REAL_SAVES_DIR, "real.save"));

        List<String> saves = parser.listSaves();

        assertEquals(1, saves.size());
        assertEquals("real.save", saves.getFirst());
    }

    @Test
    void testDelete() throws IOException {
        parser.listSaves(); // Force makeSavesDir()

        String filename = "ToDelete";
        new File(REAL_SAVES_DIR + "/" + filename + ".save").createNewFile();
        assertTrue(parser.hasSaves());


        parser.delete(filename + ".save");


        assertFalse(parser.hasSaves());
        File f = new File(REAL_SAVES_DIR + "/" + filename + ".save");
        assertFalse(f.exists());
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
        assertTrue(success, "This parser returns true when writing is successful.");

        File file = new File(REAL_SAVES_DIR + "/" + saveName + ".save");
        assertTrue(file.exists());

        Save loadedSave = parser.load(saveName + ".save");



        assertEquals(originalSave.getRoomID(), loadedSave.getRoomID());
        assertEquals(originalSave.getPlayerPosition(), loadedSave.getPlayerPosition());
        assertEquals(8, loadedSave.getPlayerHealth());


        Assertions.assertNotNull(loadedSave.getInventory());


        assertEquals(1, loadedSave.getOpenedDoors().size());
        assertEquals(1, loadedSave.getOpenedDoors().get(0).get(0)); // RoomX


        assertTrue(loadedSave.getDeadEnemies().contains("Goblin_King"));
        assertTrue(loadedSave.getCollectedItems().contains("Rare_Gem"));

        assertTrue(loadedSave.getCompletedQuestTitles().contains("Tutorial"));

        assertEquals(state.toString(), loadedSave.getNpcQuestStates().get("Villager"));


        assertTrue(loadedSave.hasActiveQuest());
        Save.ActiveQuestData loadedAq = loadedSave.getActiveQuest();
        assertEquals("Kill Rats", loadedAq.title);
        assertEquals(100, loadedAq.rewardAmount);
        assertEquals("Gold", loadedAq.rewardItem);
    }

    @Test
    void testIsValidReturnsFalseForInvalidSave() {
        SavesParser parser = new SavesParser();

        Save invalidSave = new Save(""); // invalid name
        assertFalse(parser.isValid(invalidSave.getSaveFile()));

        invalidSave = new Save("Invalid/Name"); // invalid name -> forbidden characters
        assertFalse(parser.isValid(invalidSave.getSaveFile()));
    }

    @Test
    void testWriteSaveWithInvalidSaveReturnsFalse() throws IOException {
        SavesParser parser = new SavesParser();
        Save invalidSave = new Save(""); // invalid name
        assertFalse(parser.writeSave(invalidSave));
    }

    @Test
    void testActiveQuestWithNullReward() throws IOException {
        SavesParser parser = new SavesParser();
        Save save = new Save("Quest_NoReward");

        Save.ActiveQuestData aq = new Save.ActiveQuestData();
        aq.type = "KILL";
        aq.title = "Slay Rats";
        aq.description = "Go slay some rats ig";
        aq.rewardItem = null;
        aq.rewardAmount = 0;
        aq.target = "target type";
        aq.ownerNPC = "npc name";
        aq.progress = 1;
        aq.state = "IN_PROGRESS";
        save.setActiveQuest(aq);

        assertTrue(parser.writeSave(save));

        Save loaded = parser.load("Quest_NoReward.save");
        assertTrue(loaded.hasActiveQuest());
        Assertions.assertNull(loaded.getActiveQuest().rewardItem);
        assertEquals(0, loaded.getActiveQuest().rewardAmount);
    }

    @Test
    void testActiveQuestWithReward() throws IOException {
        SavesParser parser = new SavesParser();
        Save save = new Save("Quest_Reward");

        Save.ActiveQuestData aq = new Save.ActiveQuestData();
        aq.type = "KILL";
        aq.title = "Slay Rats";
        aq.description = "Go slay some rats ig";
        aq.rewardItem = "long sword";
        aq.rewardAmount = 1;
        aq.target = "target type";
        aq.ownerNPC = "the goat";
        aq.progress = 1;
        aq.state = "CLAIM_REWARD";
        save.setActiveQuest(aq);

        assertTrue(parser.writeSave(save));

        Save loaded = parser.load("Quest_Reward.save");
        assertTrue(loaded.hasActiveQuest());
        assertEquals(1, loaded.getActiveQuest().rewardAmount);
        assertEquals("long sword", loaded.getActiveQuest().rewardItem);
        assertEquals("Go slay some rats ig", loaded.getActiveQuest().description);
        assertEquals("target type", loaded.getActiveQuest().target);
        assertEquals("the goat", loaded.getActiveQuest().ownerNPC);
    }

    @Test
    void testCompletedQuest() throws IOException {
        SavesParser parser = new SavesParser();
        Save save = new Save("Completed_Quest");

        save.addCompletedQuest("Kill Dragon");
        save.addCompletedQuest("Find Ring");
        save.addCompletedQuest("Kill Dragon");

        assertTrue(parser.writeSave(save));

        Save loaded = parser.load("Completed_Quest.save");
        assertFalse(loaded.hasActiveQuest());
        assertEquals(2, loaded.getCompletedQuestTitles().size());
        Assertions.assertTrue(loaded.getCompletedQuestTitles().contains("Find Ring"));
        Assertions.assertTrue(loaded.getCompletedQuestTitles().contains("Kill Dragon"));
    }

    @Test
    void testEmptyInventorySaveAndLoad() throws IOException {
        SavesParser parser = new SavesParser();
        Save save = new Save("EmptyInventory");

        save.setInventory(new Inventory()); // empty inventory
        assertTrue(parser.writeSave(save));

        Save loaded = parser.load("EmptyInventory.save");
        Assertions.assertNotNull(loaded.getInventory());
        assertTrue(loaded.getInventory().enumerateItems().isEmpty());
    }

    @Test
    void testNonEmptyInventorySaveAndLoad() throws IOException {
        SavesParser parser = new SavesParser();
        Save save = new Save("NonEmptyInventory");

        Inventory inventory = new Inventory();
        inventory.addItem(new Item("red key"), 1);
        inventory.addItem(new Item("coin"), 5);
        save.setInventory(inventory);
        assertTrue(parser.writeSave(save));

        Save loaded = parser.load("NonEmptyInventory.save");
        Assertions.assertNotNull(loaded.getInventory());
        assertFalse(loaded.getInventory().enumerateItems().isEmpty());
        assertEquals(1, loaded.getInventory().getItemAmount(new Item("red key")));
        assertEquals(5, loaded.getInventory().getItemAmount(new Item("coin")));
    }

    @Test
    void testLoadWithBlankLinesAndUnknownHeaders() throws IOException {
        // manually create a save with invalid parameters / headers
        String filename = "WeirdFile.save";
        Path path = Paths.get("Saves", filename);
        Files.createDirectories(path.getParent());
        Files.write(path, List.of(
                "",
                "ROOM 1 2",
                "",
                "PLAYER 3 4",
                "UNKNOWN HEADER",
                "PLAYER HEALTH",
                "10",
                ""
        ));

        SavesParser parser = new SavesParser();
        Save loaded = parser.load(filename);
        assertEquals(new Position(1,2), loaded.getRoomID());
        assertEquals(new Position(3,4), loaded.getPlayerPosition());
        assertEquals(10, loaded.getPlayerHealth());
    }

    @Test
    void testPlayerHealth() throws IOException {
        Save save = new Save("Health");
        save.setPlayerHealth(5);
        parser.writeSave(save);

        Save loaded = parser.load("Health.save");
        assertEquals(5, loaded.getPlayerHealth());
    }
}