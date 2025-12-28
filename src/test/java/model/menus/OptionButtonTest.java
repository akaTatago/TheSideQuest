package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OptionButtonTest {

    @Test
    void testConstructorWithDefaultSelectable() {
        // Arrange & Act
        // Usamos o construtor de 3 argumentos
        OptionButton button = new OptionButton("Start", TextColor.ANSI.WHITE, TextColor.ANSI.RED);

        // Assert
        assertEquals("Start", button.getName());
        assertEquals(TextColor.ANSI.WHITE, button.getColor());
        assertEquals(TextColor.ANSI.RED, button.getSelectedColor());

        // Verifica se o valor padrão de selectable é TRUE
        assertTrue(button.isSelectable());
    }

    @Test
    void testConstructorWithCustomSelectable() {
        // Arrange & Act
        // Usamos o construtor de 4 argumentos, passando false
        OptionButton button = new OptionButton("Load", TextColor.ANSI.BLUE, TextColor.ANSI.GREEN, false);

        // Assert
        assertEquals("Load", button.getName());
        assertFalse(button.isSelectable());
    }

    @Test
    void testSetSelectable() {
        // Arrange
        OptionButton button = new OptionButton("Exit", TextColor.ANSI.WHITE, TextColor.ANSI.RED);
        assertTrue(button.isSelectable()); // Confirma estado inicial

        // Act
        button.setSelectable(false);

        // Assert
        assertFalse(button.isSelectable());

        // Act again (reverter)
        button.setSelectable(true);
        assertTrue(button.isSelectable());
    }
}