package model.menus.saves;

import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class SaveBeforeCloseTest {

    @Test
    void testMenuTitleAndSize() {
        // Arrange
        SaveBeforeClose menu = new SaveBeforeClose();

        // Assert - Verificar título
        // Nota: O título é uma lista, verificamos o primeiro elemento
        Assertions.assertEquals("ARE YOU SURE YOU WANT TO QUIT?", menu.getTitle().get(0));

        // Assert - Verificar se tem 3 botões
        Assertions.assertEquals(3, menu.getOptions().size(), "O menu deve ter exatamente 3 opções.");
    }

    @Test
    void testButtonNames() {
        // Arrange
        SaveBeforeClose menu = new SaveBeforeClose();
        List<OptionButton> options = menu.getOptions();

        // Assert - Verificar os nomes exatos usando getName()
        Assertions.assertEquals("NO. GO BACK", options.get(0).getName());
        Assertions.assertEquals("YES. SAVE AND QUIT", options.get(1).getName());
        Assertions.assertEquals("YES. QUIT WITHOUT SAVING", options.get(2).getName());
    }

    @Test
    void testButtonColors() {
        // Arrange
        SaveBeforeClose menu = new SaveBeforeClose();
        OptionButton firstButton = menu.getOptions().get(0);

        // Assert - Verificar as cores passadas no construtor
        // No SaveBeforeClose passaste: new OptionButton(..., GREEN, RED)

        // 1. getColor() corresponde ao segundo argumento (cor normal)
        Assertions.assertEquals(TextColor.ANSI.GREEN, firstButton.getColor(), "A cor normal deve ser VERDE");

        // 2. getSelectedColor() corresponde ao terceiro argumento (cor selecionada)
        Assertions.assertEquals(TextColor.ANSI.RED, firstButton.getSelectedColor(), "A cor selecionada deve ser VERMELHA");
    }

    @Test
    void testInitialSelection() {
        // Arrange
        SaveBeforeClose menu = new SaveBeforeClose();

        // Assert
        // O construtor define "this.setSelectedButton(0)"
        Assertions.assertEquals(0, menu.getSelectedButtonIndex());
        Assertions.assertEquals("NO. GO BACK", menu.getSelectedButton().getName());
    }

    @Test
    void testNavigation() {
        // Teste rápido para garantir que os botões são navegáveis
        SaveBeforeClose menu = new SaveBeforeClose();

        // Começa no 0
        Assertions.assertEquals(0, menu.getSelectedButtonIndex());

        // Desce para o 1
        menu.setSelectedButtonNext();
        Assertions.assertEquals(1, menu.getSelectedButtonIndex());
        Assertions.assertEquals("YES. SAVE AND QUIT", menu.getSelectedButton().getName());
    }
}