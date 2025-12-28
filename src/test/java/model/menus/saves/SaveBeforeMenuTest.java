package model.menus.saves;

import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class SaveBeforeMenuTest {

    @Test
    void testMenuTitleAndSize() {
        // Arrange
        SaveBeforeMenu menu = new SaveBeforeMenu();

        // Assert - Validar o título
        Assertions.assertEquals("ARE YOU SURE YOU WANT TO LEAVE TO THE MENU?", menu.getTitle().get(0));

        // Assert - Validar o número de opções (3 botões)
        Assertions.assertEquals(3, menu.getOptions().size());
    }

    @Test
    void testButtonNames() {
        // Arrange
        SaveBeforeMenu menu = new SaveBeforeMenu();
        List<OptionButton> options = menu.getOptions();

        // Assert - Validar o texto exato de cada botão
        Assertions.assertEquals("NO. GO BACK", options.get(0).getName());
        Assertions.assertEquals("YES. SAVE AND GO TO THE MENU", options.get(1).getName());
        Assertions.assertEquals("YES. GO TO THE MENU WITHOUT SAVING", options.get(2).getName());
    }

    @Test
    void testButtonColors() {
        // Arrange
        SaveBeforeMenu menu = new SaveBeforeMenu();
        OptionButton button = menu.getOptions().get(0);

        // Assert - Validar as cores (Verde normal, Vermelho selecionado)
        Assertions.assertEquals(TextColor.ANSI.GREEN, button.getColor());
        Assertions.assertEquals(TextColor.ANSI.RED, button.getSelectedColor());
    }

    @Test
    void testInitialSelection() {
        // Arrange
        SaveBeforeMenu menu = new SaveBeforeMenu();

        // Assert - O menu deve iniciar com a primeira opção (índice 0) selecionada
        Assertions.assertEquals(0, menu.getSelectedButtonIndex());
        Assertions.assertEquals("NO. GO BACK", menu.getSelectedButton().getName());
    }
}