package model.menus;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    // 1. Criamos uma implementação concreta apenas para teste
    // Isto permite-nos testar a lógica da classe abstrata Menu
    static class MenuStub extends Menu {
        public MenuStub(List<OptionButton> buttons) {
            super(Arrays.asList("Test Menu"));
            this.options = buttons;
            // Define o botão inicial (obrigatório pela lógica da classe pai)
            this.setSelectedButton(0);
        }
    }

    private MenuStub menu;
    private OptionButton btn1;
    private OptionButton btn2;
    private OptionButton btn3;

    @BeforeEach
    void setUp() {
        // Criar 3 botões simples
        // Usamos cores quaisquer, não importa para a lógica de navegação
        btn1 = new OptionButton("Btn1", TextColor.ANSI.WHITE, TextColor.ANSI.RED);
        btn2 = new OptionButton("Btn2", TextColor.ANSI.WHITE, TextColor.ANSI.RED);
        btn3 = new OptionButton("Btn3", TextColor.ANSI.WHITE, TextColor.ANSI.RED);

        // Por defeito, todos são selecionáveis
        btn1.setSelectable(true);
        btn2.setSelectable(true);
        btn3.setSelectable(true);

        menu = new MenuStub(Arrays.asList(btn1, btn2, btn3));
    }

    @Test
    void testInitialState() {
        assertEquals(0, menu.getSelectedButtonIndex());
        assertEquals(btn1, menu.getSelectedButton());
        assertEquals("Test Menu", menu.getTitle().get(0));
    }

    @Test
    void testSetSelectedButton() {
        menu.setSelectedButton(2);

        assertEquals(2, menu.getSelectedButtonIndex());
        assertEquals(btn3, menu.getSelectedButton());
    }

    // --- TESTES DE NAVEGAÇÃO "NEXT" (PARA BAIXO) ---

    @Test
    void testNextSimple() {
        // 0 -> 1
        menu.setSelectedButtonNext();
        assertEquals(1, menu.getSelectedButtonIndex());
        assertEquals(btn2, menu.getSelectedButton());

        // 1 -> 2
        menu.setSelectedButtonNext();
        assertEquals(2, menu.getSelectedButtonIndex());
    }

    @Test
    void testNextBoundary() {
        // Ir para o último
        menu.setSelectedButton(2);

        // Tentar ir para o próximo (não existe)
        menu.setSelectedButtonNext();

        // Deve manter-se no 2
        assertEquals(2, menu.getSelectedButtonIndex());
    }

    @Test
    void testNextSkipsUnselectable() {
        // Configuração: Btn1 (S) -> Btn2 (NÃO S) -> Btn3 (S)
        btn2.setSelectable(false);

        // Começa no 0
        menu.setSelectedButton(0);

        // Act: Próximo
        menu.setSelectedButtonNext();

        // Assert: Deve ter saltado o índex 1 e ido para o 2
        assertEquals(2, menu.getSelectedButtonIndex());
        assertEquals(btn3, menu.getSelectedButton());
    }

    @Test
    void testNextStaysIfPathBlocked() {
        // Configuração: Btn2 (S) -> Btn3 (NÃO S)
        // Estamos no penúltimo, o último está desativado.
        btn3.setSelectable(false);
        menu.setSelectedButton(1);

        menu.setSelectedButtonNext();

        // Deve ficar no 1, porque o próximo não é válido e não há mais depois
        assertEquals(1, menu.getSelectedButtonIndex());
    }

    // --- TESTES DE NAVEGAÇÃO "PREVIOUS" (PARA CIMA) ---

    @Test
    void testPreviousSimple() {
        menu.setSelectedButton(2); // Começa no fim

        // 2 -> 1
        menu.setSelectedButtonPrevious();
        assertEquals(1, menu.getSelectedButtonIndex());

        // 1 -> 0
        menu.setSelectedButtonPrevious();
        assertEquals(0, menu.getSelectedButtonIndex());
    }

    @Test
    void testPreviousBoundary() {
        menu.setSelectedButton(0); // Começa no início

        // Tentar ir para trás
        menu.setSelectedButtonPrevious();

        // Mantém-se no 0
        assertEquals(0, menu.getSelectedButtonIndex());
    }

    @Test
    void testPreviousSkipsUnselectable() {
        // Configuração: Btn1 (S) <- Btn2 (NÃO S) <- Btn3 (S)
        btn2.setSelectable(false);

        // Começa no 3 (índice 2)
        menu.setSelectedButton(2);

        // Act: Anterior
        menu.setSelectedButtonPrevious();

        // Assert: Deve saltar o 1 e ir para o 0
        assertEquals(0, menu.getSelectedButtonIndex());
        assertEquals(btn1, menu.getSelectedButton());
    }
}