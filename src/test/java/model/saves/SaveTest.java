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

        // Verifica valores iniciais definidos no construtor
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

        // Inicialmente a posição é (-1, -1), logo deve estar vazio
        Assertions.assertTrue(save.isEmpty());

        // Alteramos a posição
        save.setPlayerPosition(new Position(5, 5));

        // Agora não deve estar vazio
        Assertions.assertFalse(save.isEmpty());
    }

    @Test
    void testIsValidNameLogic() {
        Save save = new Save("dummy");

        // Casos Válidos
        Assertions.assertTrue(save.isValid("Save1"));
        Assertions.assertTrue(save.isValid("My_Save-File"));

        // Casos Inválidos
        Assertions.assertFalse(save.isValid(""), "Nome vazio deve ser inválido");
        Assertions.assertFalse(save.isValid(".Hidden"), "Não pode começar por símbolo");
        Assertions.assertFalse(save.isValid("-DashStart"), "Não pode começar por hífen");
        Assertions.assertFalse(save.isValid("Save With Space"), "Espaços não devem ser permitidos");
        Assertions.assertFalse(save.isValid("Save!"), "Caracteres especiais (!, @, etc) proibidos");
    }

    @Test
    void testIsValidInstanceCheck() {
        // Teste do método isValid() sem argumentos, que verifica o próprio nome do ficheiro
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

        // Verificar conteúdo da primeira porta
        List<Integer> firstDoor = doors.get(0);
        Assertions.assertEquals(1, firstDoor.get(0)); // RoomX
        Assertions.assertEquals(10, firstDoor.get(3)); // PosY
    }

    @Test
    void testDeadEnemiesSetBehavior() {
        Save save = new Save("Test");

        save.addDeadEnemy("orc_1");
        save.addDeadEnemy("goblin_2");
        save.addDeadEnemy("orc_1"); // Tentativa de duplicado

        // Como é um Set, o duplicado deve ser ignorado
        Assertions.assertEquals(2, save.getDeadEnemies().size());
        Assertions.assertTrue(save.getDeadEnemies().contains("orc_1"));
    }

    @Test
    void testCollectedItemsSetBehavior() {
        Save save = new Save("Test");

        save.addCollectedItem("sword_epic");
        save.addCollectedItem("potion_hp");
        save.addCollectedItem("sword_epic"); // Duplicado

        Assertions.assertEquals(2, save.getCollectedItems().size());
    }

    @Test
    void testNpcQuestStates() {
        Save save = new Save("Test");

        // Em vez de Mock, usamos um valor real do Enum.
        // Vou usar QuestState.values()[0] para pegar o primeiro estado que existir no teu código
        // (ex: NOT_STARTED, STARTED, etc), assim funciona independente dos nomes que deste.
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
        save.addCompletedQuest("Kill Dragon"); // Tentar adicionar a mesma quest novamente

        Assertions.assertEquals(2, save.getCompletedQuestTitles().size());
        Assertions.assertTrue(save.getCompletedQuestTitles().contains("Find Ring"));
    }

    @Test
    void testActiveQuestData() {
        Save save = new Save("Test");
        Assertions.assertFalse(save.hasActiveQuest());

        // Criar dados da quest
        Save.ActiveQuestData questData = new Save.ActiveQuestData();
        questData.title = "Hero Journey";
        questData.progress = 50;

        // Atribuir ao save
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