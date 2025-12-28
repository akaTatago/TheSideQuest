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
        Assertions.assertTrue(created, "Não foi possível criar o ficheiro de teste. Verifica permissões de escrita.");


        NewSave newSave = new NewSave();


        String inputName = TEST_FILENAME + FILE_EXTENSION;

        for (char c : inputName.toCharArray()) {
            newSave.addChar(c);
        }


        boolean isValid = newSave.isValid();


        Assertions.assertFalse(isValid, "Deve retornar false porque o ficheiro " + inputName + " já existe na pasta Saves.");
    }

    @Test
    void testIsValid_ReturnsTrueIfFileDoesNotExist() {

        NewSave newSave = new NewSave();


        String inputName = TEST_FILENAME + FILE_EXTENSION;
        for (char c : inputName.toCharArray()) {
            newSave.addChar(c);
        }


        boolean isValid = newSave.isValid();


        Assertions.assertTrue(isValid, "Deve retornar true porque o ficheiro não existe no disco.");
    }
}