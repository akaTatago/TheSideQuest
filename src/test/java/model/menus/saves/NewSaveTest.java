package model.menus.saves;

import model.saves.SavesParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

class NewSaveTest {


    private static final String SAVE_DIRECTORY = "Saves/";


    private static final String FILE_EXTENSION = ".save";

    private static final String TEST_FILENAME = "IntegrationTestFile";

    @BeforeEach
    @AfterEach
    void cleanUp() {

        File file = new File(SAVE_DIRECTORY + TEST_FILENAME + FILE_EXTENSION);
        if (file.exists()) {
            file.delete();
        }


        File dir = new File(SAVE_DIRECTORY);
        if (dir.exists() && dir.listFiles().length == 0) {
            dir.delete();
        }
    }

    @Test
    void testIsValid_ReturnsFalseIfFileAlreadyExists() throws IOException {

        File directory = new File(SAVE_DIRECTORY);
        if (!directory.exists()) {
            directory.mkdirs();
        }


        File file = new File(SAVE_DIRECTORY + TEST_FILENAME + FILE_EXTENSION);
        boolean created = file.createNewFile();
        Assertions.assertTrue(created, "Could not create the test/save file. Perhaps, check writing permissions.");


        NewSave newSave = new NewSave();


        String inputName = TEST_FILENAME + FILE_EXTENSION;

        for (char c : inputName.toCharArray()) {
            newSave.addChar(c);
        }


        boolean isValid = newSave.isValid();


        Assertions.assertFalse(isValid, "Must return false because the save " + inputName + " already exists in Saves.");
    }

    @Test
    void testIsValid_ReturnsTrueIfFileDoesNotExist() {

        NewSave newSave = new NewSave();


        String inputName = TEST_FILENAME + FILE_EXTENSION;
        for (char c : inputName.toCharArray()) {
            newSave.addChar(c);
        }


        boolean isValid = newSave.isValid();


        Assertions.assertTrue(isValid, "Must return true because the save does not yet exist in Saves.");
    }

    @Test
    void testAddCharAndGetName() {
        NewSave newSave = new NewSave();

        newSave.addChar('a');
        newSave.addChar('b');
        newSave.addChar('c');

        Assertions.assertEquals("abc", newSave.getName());
    }

    @Test
    void testRemoveLastChar() {
        NewSave newSave = new NewSave();

        newSave.addChar('a');
        newSave.addChar('b');

        newSave.removeLastChar();
        Assertions.assertEquals("a", newSave.getName());

        newSave.removeLastChar();
        Assertions.assertEquals("", newSave.getName());

        newSave.removeLastChar();
        Assertions.assertEquals("", newSave.getName());
        Assertions.assertFalse(newSave.isValid());
    }
}