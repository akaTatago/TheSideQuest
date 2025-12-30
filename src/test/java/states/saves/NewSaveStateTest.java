package states.saves;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.saves.NewSaveController;
import model.enums.Command;
import model.menus.saves.NewSave;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class NewSaveStateTest {

    private NewSaveState newSaveState;
    private NewSave mockModel;

    private NewSaveController spyController;

    @BeforeEach
    void setUp() {
        mockModel = mock(NewSave.class);

        newSaveState = new NewSaveState(mockModel);
    }

    @Test
    void testGetCommand_BasicMapping() {

        Assertions.assertEquals(Command.SELECT, newSaveState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.BACKSPACE, newSaveState.getCommand(new KeyStroke(KeyType.Backspace)));
        Assertions.assertEquals(Command.CLOSE_GAME, newSaveState.getCommand(new KeyStroke(KeyType.Escape)));
        Assertions.assertEquals(Command.FORCE_CLOSE_GAME, newSaveState.getCommand(new KeyStroke(KeyType.EOF)));
    }

    @Test
    void testGetControllerAndViewer_Types() {

        Assertions.assertInstanceOf(NewSaveController.class, newSaveState.getController());
        Assertions.assertNotNull(newSaveState.getViewer());
    }

    @Test
    void testGetCommand_CharacterInteraction() {
        KeyStroke key = new KeyStroke('a', false, false);

        Assertions.assertEquals(Command.NONE, newSaveState.getCommand(key));
    }
}