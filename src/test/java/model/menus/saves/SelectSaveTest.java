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



    @BeforeEach
    void setUp() {
        File realDir = new File(REAL_SAVES_DIR);
        File backupDir = new File(BACKUP_SAVES_DIR);


        if (realDir.exists()) {
            boolean renamed = realDir.renameTo(backupDir);
            if (!renamed) {

                System.err.println("WARNING: Could not move the original Saves folder... The tests may fail.");
            }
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
    void testLoadSaveIsDisabledWhenFolderIsEmpty() {

        SelectSave menu = new SelectSave();
        List<OptionButton> options = menu.getOptions();


        Assertions.assertFalse(options.get(1).isSelectable(),
                "Since the Saves folder is empty, the 'LOAD SAVE' option/menu must not be selectable/available.");
    }

    @Test
    void testLoadSaveIsEnabledWhenSaveExists() throws IOException {

        File dummyFile = new File(REAL_SAVES_DIR + "/" + DUMMY_SAVE);
        dummyFile.createNewFile();


        SelectSave menu = new SelectSave();
        List<OptionButton> options = menu.getOptions();

        Assertions.assertTrue(options.get(1).isSelectable(),
                "Since a dummy file has been created, the 'LOAD SAVE' button must be selectable");
    }

    @Test
    void testVisualStructure() {
        SelectSave menu = new SelectSave();

        Assertions.assertEquals("S A V E   S E L E C T O R", menu.getTitle().get(0));

        Assertions.assertEquals("NEW SAVE", menu.getOptions().get(0).getName());
        Assertions.assertEquals("GO BACK", menu.getOptions().get(2).getName());

        Assertions.assertEquals(TextColor.ANSI.GREEN, menu.getOptions().get(0).getColor());
        Assertions.assertEquals(TextColor.ANSI.RED, menu.getOptions().get(0).getSelectedColor());
    }
}