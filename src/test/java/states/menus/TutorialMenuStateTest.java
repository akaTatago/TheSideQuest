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

        Assertions.assertInstanceOf(TutorialMenuController.class, tutorialMenuState.getController());
        Assertions.assertNotNull(tutorialMenuState.getViewer());
    }

    @Test
    void testGetCommand_SelectionOnly() {

        Assertions.assertEquals(Command.SELECT, tutorialMenuState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.SELECT, tutorialMenuState.getCommand(new KeyStroke('z', false, false)));
        Assertions.assertEquals(Command.SELECT, tutorialMenuState.getCommand(new KeyStroke('Z', false, false)));
    }

    @Test
    void testGetCommand_NoNavigation() {

        Command upResult = tutorialMenuState.getCommand(new KeyStroke(KeyType.ArrowUp));
        Assertions.assertNotEquals(Command.UP, upResult, "Tutorial mut ignore the UP command");
    }

    @Test
    void testGetCommand_Inheritance() {

        Assertions.assertEquals(Command.BACK, tutorialMenuState.getCommand(new KeyStroke(KeyType.Escape)));
    }
}