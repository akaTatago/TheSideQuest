package model.menus.saves;

import model.saves.SavesParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

class NewSaveTest {

    // 1. O SavesParser usa a pasta "Saves" na raiz do projeto
    private static final String SAVE_DIRECTORY = "Saves/";

    // 2. O SavesParser só lê ficheiros que terminam em ".save"
    private static final String FILE_EXTENSION = ".save";

    private static final String TEST_FILENAME = "IntegrationTestFile";

    @BeforeEach
    @AfterEach
    void cleanUp() {
        // Limpeza de segurança
        File file = new File(SAVE_DIRECTORY + TEST_FILENAME + FILE_EXTENSION);
        if (file.exists()) {
            file.delete();
        }

        // Opcional: Apagar a diretoria se estiver vazia para manter o projeto limpo
        File dir = new File(SAVE_DIRECTORY);
        if (dir.exists() && dir.listFiles().length == 0) {
            dir.delete();
        }
    }

    @Test
    void testIsValid_ReturnsFalseIfFileAlreadyExists() throws IOException {
        // --- ARRANGE ---

        // 1. Criar a diretoria "Saves" se não existir (tal como o SavesParser faz)
        File directory = new File(SAVE_DIRECTORY);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // 2. Criar manualmente o ficheiro "IntegrationTestFile.save"
        File file = new File(SAVE_DIRECTORY + TEST_FILENAME + FILE_EXTENSION);
        boolean created = file.createNewFile();
        Assertions.assertTrue(created, "Não foi possível criar o ficheiro de teste. Verifica permissões de escrita.");

        // 3. Preparar o NewSave
        NewSave newSave = new NewSave();

        // IMPORTANTE: Como o NewSave compara strings exatas e o SavesParser retorna "Nome.save",
        // temos de simular que o utilizador escreveu o nome COM a extensão para haver match.
        String inputName = TEST_FILENAME + FILE_EXTENSION;

        for (char c : inputName.toCharArray()) {
            newSave.addChar(c);
        }

        // --- ACT ---
        // O método vai ler a pasta "Saves", encontrar "IntegrationTestFile.save"
        // e ver que é igual ao nome atual.
        boolean isValid = newSave.isValid();

        // --- ASSERT ---
        Assertions.assertFalse(isValid, "Deve retornar false porque o ficheiro " + inputName + " já existe na pasta Saves.");
    }

    @Test
    void testIsValid_ReturnsTrueIfFileDoesNotExist() {
        // --- ARRANGE ---
        NewSave newSave = new NewSave();

        // Simular input do utilizador
        String inputName = TEST_FILENAME + FILE_EXTENSION;
        for (char c : inputName.toCharArray()) {
            newSave.addChar(c);
        }

        // --- ACT ---
        // O ficheiro foi apagado no @BeforeEach, logo não existe.
        boolean isValid = newSave.isValid();

        // --- ASSERT ---
        Assertions.assertTrue(isValid, "Deve retornar true porque o ficheiro não existe no disco.");
    }
}