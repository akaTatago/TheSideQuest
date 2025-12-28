package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PauseMenuTest {

    @Test
    void testMenuInitialization() {
        PauseMenu menu = new PauseMenu();

        // Verificar se tem exatamente 4 botões
        assertEquals(4, menu.getOptions().size());

        // Verificar se o título está correto
        assertEquals("P A U S E D", menu.getTitle().get(0));
    }

    @Test
    void testButtonLabelsAndOrder() {
        PauseMenu menu = new PauseMenu();

        // Verifica os textos pela ordem exata
        assertEquals("RESUME", menu.getOptions().get(0).getName());
        assertEquals("TITLE MENU", menu.getOptions().get(1).getName());
        assertEquals("SAVE AND EXIT", menu.getOptions().get(2).getName());
        assertEquals("EXIT", menu.getOptions().get(3).getName());
    }

    @Test
    void testButtonColors() {
        PauseMenu menu = new PauseMenu();

        // Verifica as cores do primeiro botão (assumindo que os outros são iguais)
        OptionButton firstButton = menu.getOptions().get(0);

        assertEquals(TextColor.ANSI.GREEN, firstButton.getColor());
        assertEquals(TextColor.ANSI.RED, firstButton.getSelectedColor());
    }

    @Test
    void testInitialSelection() {
        PauseMenu menu = new PauseMenu();

        // O índice inicial deve ser 0 (RESUME)
        assertEquals(0, menu.getSelectedButtonIndex());

        // O objeto selecionado deve ser o primeiro da lista
        assertSame(menu.getOptions().get(0), menu.getSelectedButton());
    }
}