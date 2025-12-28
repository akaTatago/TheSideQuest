package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameOverMenuTest {

    @Test
    void testMenuInitialization() {
        GameOverMenu menu = new GameOverMenu();

        // Correção: Usar menu.getOptions().size()
        assertEquals(3, menu.getOptions().size());
    }

    @Test
    void testButtonLabels() {
        GameOverMenu menu = new GameOverMenu();

        // Correção: Aceder à lista de opções diretamente
        assertEquals("LOAD SAVE", menu.getOptions().get(0).getName());
        assertEquals("TITLE MENU", menu.getOptions().get(1).getName());
        assertEquals("EXIT", menu.getOptions().get(2).getName());
    }

    @Test
    void testButtonColors() {
        GameOverMenu menu = new GameOverMenu();

        // Pega no primeiro botão
        OptionButton firstButton = menu.getOptions().get(0);

        // Verifica as cores
        assertEquals(TextColor.ANSI.GREEN, firstButton.getColor());
        assertEquals(TextColor.ANSI.RED, firstButton.getSelectedColor());
    }

    @Test
    void testInitialSelection() {
        GameOverMenu menu = new GameOverMenu();

        // Correção: Verificar o índice selecionado
        assertEquals(0, menu.getSelectedButtonIndex());

        // Verifica se o objeto "selectedButton" é exatamente o primeiro da lista
        assertSame(menu.getOptions().get(0), menu.getSelectedButton());
    }
}