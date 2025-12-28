package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TutorialMenuTest {

    @Test
    void testMenuTitle() {
        TutorialMenu menu = new TutorialMenu();

        // O título ASCII tem 6 linhas
        assertEquals(6, menu.getTitle().size());
    }

    @Test
    void testInstructionsContent() {
        TutorialMenu menu = new TutorialMenu();
        List<String> instructions = menu.getInstructions();

        // Verifica se a lista não é nula
        assertNotNull(instructions);

        // CORREÇÃO: O tamanho real da lista é 20
        assertEquals(20, instructions.size());

        // Verifica o conteúdo da primeira e da última linha
        assertEquals("How to Play:", instructions.get(0));

        // CORREÇÃO: Como o tamanho é 20, o último índice é 19
        assertEquals("Good Luck!", instructions.get(19));

        // Verifica se uma instrução específica existe
        assertTrue(instructions.contains("2. Press 'Z' to Attack the Enemies."));
    }

    @Test
    void testOptionsInitialization() {
        TutorialMenu menu = new TutorialMenu();

        // Deve ter apenas 1 botão: EXIT
        assertEquals(1, menu.getOptions().size());
        assertEquals("EXIT", menu.getOptions().get(0).getName());
    }

    @Test
    void testButtonColors() {
        TutorialMenu menu = new TutorialMenu();
        OptionButton exitButton = menu.getOptions().get(0);

        // Verifica as cores: White (Normal) / Green (Selecionado)
        assertEquals(TextColor.ANSI.WHITE, exitButton.getColor());
        assertEquals(TextColor.ANSI.GREEN, exitButton.getSelectedColor());
    }

    @Test
    void testInitialSelection() {
        TutorialMenu menu = new TutorialMenu();

        // Como só há 1 botão, deve começar selecionado no índice 0
        assertEquals(0, menu.getSelectedButtonIndex());
        assertEquals("EXIT", menu.getSelectedButton().getName());
    }
}