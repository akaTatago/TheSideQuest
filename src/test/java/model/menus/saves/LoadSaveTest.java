package model.menus.saves;

import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LoadSaveTest {

    // IMPORTANTE: Tem de ser "Saves" com 'S' grande, tal como no teu SavesParser
    private static final String FOLDER_NAME = "Saves";

    private File savesDirectory;
    private File saveFile1;
    private File saveFile2;

    @BeforeEach
    void setUp() throws IOException {
        // 1. Criar a pasta "Saves" na raiz do projeto
        savesDirectory = new File(FOLDER_NAME);
        if (!savesDirectory.exists()) {
            savesDirectory.mkdir();
        }

        // 2. Criar ficheiros de teste falsos dentro dessa pasta
        saveFile1 = new File(savesDirectory, "hero_level_10.save");
        saveFile1.createNewFile();

        saveFile2 = new File(savesDirectory, "boss_fight.save");
        saveFile2.createNewFile();
    }

    @AfterEach
    void tearDown() {
        // 3. Limpar a casa: apagar os ficheiros criados pelo teste
        if (saveFile1 != null && saveFile1.exists()) saveFile1.delete();
        if (saveFile2 != null && saveFile2.exists()) saveFile2.delete();

        // Opcional: só apagamos a pasta se estiver vazia para não estragar os teus saves reais
        if (savesDirectory.exists() && savesDirectory.list() != null && savesDirectory.list().length == 0) {
            savesDirectory.delete();
        }
    }

    @Test
    void testLoadSaveMenuInitialization() {
        // Debug: Para teres a certeza onde ele está a criar os ficheiros
        System.out.println("Teste a rodar em: " + savesDirectory.getAbsolutePath());

        // Act - Ao fazer new LoadSave(), ele chama o SavesParser() que vai ler a pasta "Saves"
        LoadSave menu = new LoadSave();
        List<OptionButton> options = menu.getOptions();

        // Assert

        // Verifica se encontrou os botões esperados
        boolean foundGoBack = false;
        boolean foundHero = false;
        boolean foundBoss = false;

        for (OptionButton btn : options) {
            if (btn.getName().equals("GO BACK")) foundGoBack = true;

            // O parser remove a extensão ".save", por isso procuramos apenas o nome
            if (btn.getName().equals("hero_level_10")) foundHero = true;
            if (btn.getName().equals("boss_fight")) foundBoss = true;
        }

        assertTrue(foundGoBack, "O botão 'GO BACK' deve existir sempre.");
        assertTrue(foundHero, "O menu devia ter encontrado o ficheiro 'hero_level_10.save'");
        assertTrue(foundBoss, "O menu devia ter encontrado o ficheiro 'boss_fight.save'");
    }

    @Test
    void testButtonOrderAndColors() {
        // Assume-se que o "GO BACK" é adicionado primeiro, ou está na lista
        LoadSave menu = new LoadSave();
        List<OptionButton> options = menu.getOptions();

        // Verifica cores do botão GO BACK (índice 0)
        OptionButton goBack = options.get(0);
        assertEquals("GO BACK", goBack.getName());
        assertEquals(TextColor.ANSI.GREEN, goBack.getColor());
        assertEquals(TextColor.ANSI.RED, goBack.getSelectedColor());

        // Verifica cores de um botão de save (procura um save qualquer na lista)
        OptionButton saveBtn = null;
        for (OptionButton btn : options) {
            if (!btn.getName().equals("GO BACK")) {
                saveBtn = btn;
                break;
            }
        }

        if (saveBtn != null) {
            assertEquals(TextColor.ANSI.WHITE, saveBtn.getColor());
            assertEquals(TextColor.ANSI.WHITE_BRIGHT, saveBtn.getSelectedColor());
        }
    }
}