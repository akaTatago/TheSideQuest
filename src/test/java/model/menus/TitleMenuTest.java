package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TitleMenuTest {

    @Test
    void testTitleAsciiArt() {
        // Act
        TitleMenu menu = new TitleMenu();

        // Assert
        // O teu título tem 6 linhas de Strings na lista
        assertEquals(6, menu.getTitle().size());

        // Verifica se a primeira linha não está vazia (sanity check)
        assertFalse(menu.getTitle().get(0).isEmpty());
    }

    @Test
    void testOptionsInitialization() {
        // Act
        TitleMenu menu = new TitleMenu();

        // Assert - Número de botões
        assertEquals(3, menu.getOptions().size());

        // Assert - Ordem e Texto dos botões (conforme o teu código)
        assertEquals("START", menu.getOptions().get(0).getName());
        assertEquals("EXIT", menu.getOptions().get(1).getName());
        assertEquals("TUTORIAL", menu.getOptions().get(2).getName());
    }

    @Test
    void testButtonColors() {
        // Act
        TitleMenu menu = new TitleMenu();
        OptionButton startButton = menu.getOptions().get(0);

        // Assert - As cores definidas no código: White (normal), Green (selecionado)
        assertEquals(TextColor.ANSI.WHITE, startButton.getColor());
        assertEquals(TextColor.ANSI.GREEN, startButton.getSelectedColor());
    }

    @Test
    void testInitialSelection() {
        // Act
        TitleMenu menu = new TitleMenu();

        // Assert - O botão selecionado por defeito deve ser o 0 (START)
        assertEquals(0, menu.getSelectedButtonIndex());
        assertEquals("START", menu.getSelectedButton().getName());
    }
}