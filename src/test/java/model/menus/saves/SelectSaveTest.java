package model.menus.saves;

import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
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

class SelectSaveTest {

    private static final String REAL_SAVES_DIR = "Saves";
    private static final String BACKUP_SAVES_DIR = "Saves_BACKUP_TESTING";
    private static final String DUMMY_SAVE = "TestDummy.save";

    // --- CONFIGURAÇÃO DO AMBIENTE (ISOLAMENTO) ---

    @BeforeEach
    void setUp() {
        File realDir = new File(REAL_SAVES_DIR);
        File backupDir = new File(BACKUP_SAVES_DIR);

        // 1. Se a pasta real "Saves" existir, movemos para "Saves_BACKUP_TESTING"
        // Assim o SavesParser vai achar que não existem saves nenhuns.
        if (realDir.exists()) {
            boolean renamed = realDir.renameTo(backupDir);
            if (!renamed) {
                // Se falhar (ficheiro aberto?), tentamos não prosseguir para não estragar nada
                System.err.println("AVISO: Não foi possível mover a pasta Saves original. O teste pode falhar.");
            }
        }

        // 2. Garantimos que a pasta "Saves" está criada e vazia para o teste
        // (O renameTo acima move a pasta, então precisamos de criar uma nova vazia)
        new File(REAL_SAVES_DIR).mkdirs();
    }

    @AfterEach
    void tearDown() throws IOException {
        File realDir = new File(REAL_SAVES_DIR);
        File backupDir = new File(BACKUP_SAVES_DIR);

        // 1. Apagar a pasta "Saves" de teste (e o ficheiro dummy lá dentro)
        if (realDir.exists()) {
            Files.walk(realDir.toPath())
                    .sorted(Comparator.reverseOrder())
                    .map(Path::toFile)
                    .forEach(File::delete);
        }

        // 2. Restaurar a pasta original do utilizador
        if (backupDir.exists()) {
            backupDir.renameTo(realDir);
        }
    }

    // --- TESTES ---

    @Test
    void testLoadSaveIsDisabledWhenFolderIsEmpty() {
        // Arrange
        // O @BeforeEach já garantiu que a pasta "Saves" está vazia.

        // Act
        SelectSave menu = new SelectSave();
        List<OptionButton> options = menu.getOptions();

        // Assert
        // Índice 1 é o botão LOAD SAVE
        Assertions.assertFalse(options.get(1).isSelectable(),
                "Como a pasta de teste está vazia, o botão LOAD SAVE devia estar inativo.");
    }

    @Test
    void testLoadSaveIsEnabledWhenSaveExists() throws IOException {
        // Arrange
        // Criamos um save falso na pasta de teste (que está vazia)
        File dummyFile = new File(REAL_SAVES_DIR + "/" + DUMMY_SAVE);
        dummyFile.createNewFile();

        // Act
        SelectSave menu = new SelectSave();
        List<OptionButton> options = menu.getOptions();

        // Assert
        Assertions.assertTrue(options.get(1).isSelectable(),
                "Como criámos um ficheiro dummy, o botão LOAD SAVE devia estar ativo.");
    }

    @Test
    void testVisualStructure() {
        SelectSave menu = new SelectSave();

        // Validar Título
        Assertions.assertEquals("S A V E   S E L E C T O R", menu.getTitle().get(0));

        // Validar Botões Fixos
        Assertions.assertEquals("NEW SAVE", menu.getOptions().get(0).getName());
        Assertions.assertEquals("GO BACK", menu.getOptions().get(2).getName());

        // Validar Cores (Verde/Vermelho)
        Assertions.assertEquals(TextColor.ANSI.GREEN, menu.getOptions().get(0).getColor());
        Assertions.assertEquals(TextColor.ANSI.RED, menu.getOptions().get(0).getSelectedColor());
    }
}