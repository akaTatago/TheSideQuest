package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.menus.TutorialMenuController;
import model.enums.Command;
import model.menus.TutorialMenu;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.mock;

class TutorialMenuStateTest {

    private TutorialMenuState tutorialMenuState;
    private TutorialMenu mockTutorialMenu;

    @BeforeEach
    void setUp() {
        mockTutorialMenu = mock(TutorialMenu.class);
        tutorialMenuState = new TutorialMenuState(mockTutorialMenu);
    }

    @Test
    void testInitialization() {
        // Verifica se o controller e viewer são as instâncias específicas do tutorial
        Assertions.assertTrue(tutorialMenuState.getController() instanceof TutorialMenuController);
        Assertions.assertNotNull(tutorialMenuState.getViewer());
    }

    @Test
    void testGetCommand_SelectionOnly() {
        // No tutorial, apenas Enter e 'z' devem retornar SELECT
        Assertions.assertEquals(Command.SELECT, tutorialMenuState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, tutorialMenuState.getCommand(new KeyStroke('z', false, false)));
        Assertions.assertEquals(Command.SELECT, tutorialMenuState.getCommand(new KeyStroke('Z', false, false)));
    }

    @Test
    void testGetCommand_NoNavigation() {
        // Diferente dos outros menus, as setas não devem ser mapeadas aqui (devem cair no super.getCommand)
        // Se o seu State base retornar NONE para setas, o teste confirma essa restrição
        Command upResult = tutorialMenuState.getCommand(new KeyStroke(KeyType.ArrowUp));
        Assertions.assertNotEquals(Command.UP, upResult, "Tutorial não deve processar UP");
    }

    @Test
    void testGetCommand_Inheritance() {
        // Verifica se o comportamento de fechar (ex: 'q' ou Escape) herdado de State ainda funciona
        Assertions.assertEquals(Command.BACK, tutorialMenuState.getCommand(new KeyStroke(KeyType.Escape)));
    }
}