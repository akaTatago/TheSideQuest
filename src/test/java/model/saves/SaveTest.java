package model.saves;

import model.Inventory;
import model.quests.QuestState;
import model.world.elements.Position;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

class SaveTest {

    @Test
    void testConstructorAddsExtensionIfNotPresent() {
        Save save = new Save("MyGame");

        Assertions.assertEquals("MyGame.save", save.getSaveFile());
        Assertions.assertEquals("MyGame", save.getSaveName());
    }

    @Test
    void testConstructorHandlesExistingExtension() {
        Save save = new Save("MyGame.save");

        Assertions.assertEquals("MyGame.save", save.getSaveFile());
        Assertions.assertEquals("MyGame", save.getSaveName());
    }

    @Test
    void testDefaultValuesInitialization() {
        Save save = new Save("Test");


        Assertions.assertEquals(new Position(0, 0), save.getRoomID());
        Assertions.assertEquals(new Position(-1, -1), save.getPlayerPosition());
        Assertions.assertEquals(5, save.getPlayerHealth());
        Assertions.assertNotNull(save.getInventory());
        Assertions.assertNotNull(save.getOpenedDoors());
        Assertions.assertNotNull(save.getDeadEnemies());
        Assertions.assertTrue(save.getCompletedQuestTitles().isEmpty());
        Assertions.assertNull(save.getActiveQuest());
    }

    @Test
    void testIsEmpty() {
        Save save = new Save("Test");

        Assertions.assertTrue(save.isEmpty());

        save.setPlayerPosition(new Position(5, 5));

        Assertions.assertFalse(save.isEmpty());
    }

    @Test
    void testIsValidNameLogic() {
        Save save = new Save("dummy");

        Assertions.assertTrue(save.isValid("Save1"));
        Assertions.assertTrue(save.isValid("My_Save-File"));

        Assertions.assertFalse(save.isValid(""), "Empty name must be invalid");
        Assertions.assertFalse(save.isValid(".Hidden"), "Name cannot start with a symbol");
        Assertions.assertFalse(save.isValid("-DashStart"), "Name cannot start with '-'");
        Assertions.assertFalse(save.isValid("Save With Space"), "Name must not contain spaces");
        Assertions.assertFalse(save.isValid("Save!"), "Special characters (!, @, etc) are forbidden in name.");
    }

    @Test
    void testIsValidInstanceCheck() {

        Save validSave = new Save("ValidSave");
        Assertions.assertTrue(validSave.isValid());

        Save invalidSave = new Save("Invalid Save!");
        Assertions.assertFalse(invalidSave.isValid());
    }

    @Test
    void testOpenedDoors() {
        Save save = new Save("Test");

        save.addOpenedDoor(1, 1, 5, 10);
        save.addOpenedDoor(2, 2, 6, 12);

        List<List<Integer>> doors = save.getOpenedDoors();

        Assertions.assertEquals(2, doors.size());

        List<Integer> firstDoor = doors.get(0);
        Assertions.assertEquals(1, firstDoor.get(0));
        Assertions.assertEquals(10, firstDoor.get(3));
    }

    @Test
    void testDeadEnemiesSetBehavior() {
        Save save = new Save("Test");

        save.addDeadEnemy("orc_1");
        save.addDeadEnemy("goblin_2");
        save.addDeadEnemy("orc_1");


        Assertions.assertEquals(2, save.getDeadEnemies().size());
        Assertions.assertTrue(save.getDeadEnemies().contains("orc_1"));
    }

    @Test
    void testCollectedItemsSetBehavior() {
        Save save = new Save("Test");

        save.addCollectedItem("sword_epic");
        save.addCollectedItem("potion_hp");
        save.addCollectedItem("sword_epic");

        Assertions.assertEquals(2, save.getCollectedItems().size());
    }

    @Test
    void testNpcQuestStates() {
        Save save = new Save("Test");


        QuestState realState = QuestState.values()[0];
        String expectedString = realState.toString();

        save.updateNpcState("Gandalf", realState);

        Assertions.assertTrue(save.getNpcQuestStates().containsKey("Gandalf"));
        Assertions.assertEquals(expectedString, save.getNpcQuestStates().get("Gandalf"));
    }

    @Test
    void testCompletedQuestsNoDuplicates() {
        Save save = new Save("Test");

        save.addCompletedQuest("Kill Dragon");
        save.addCompletedQuest("Find Ring");
        save.addCompletedQuest("Kill Dragon");
        Assertions.assertEquals(2, save.getCompletedQuestTitles().size());
        Assertions.assertTrue(save.getCompletedQuestTitles().contains("Find Ring"));
    }

    @Test
    void testActiveQuestData() {
        Save save = new Save("Test");
        Assertions.assertFalse(save.hasActiveQuest());

        Save.ActiveQuestData questData = new Save.ActiveQuestData();
        questData.title = "Hero Journey";
        questData.progress = 50;

        save.setActiveQuest(questData);

        Assertions.assertTrue(save.hasActiveQuest());
        Assertions.assertEquals("Hero Journey", save.getActiveQuest().title);
        Assertions.assertEquals(50, save.getActiveQuest().progress);
    }

    @Test
    void testInventorySetAndGet() {
        Save save = new Save("Test");
        Inventory mockInv = Mockito.mock(Inventory.class);

        save.setInventory(mockInv);
        Assertions.assertSame(mockInv, save.getInventory());
    }
}