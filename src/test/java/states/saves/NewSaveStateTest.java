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
    // Precisamos de um spy ou mock do controller porque o State o chama diretamente
    private NewSaveController spyController;

    @BeforeEach
    void setUp() {
        mockModel = mock(NewSave.class);
        // Criamos o state. Nota: como o getController() cria um novo objeto no teu código,
        // vamos ter de lidar com isso nos testes de interação.
        newSaveState = new NewSaveState(mockModel);
    }

    @Test
    void testGetCommand_BasicMapping() {
        // Testar comandos simples
        Assertions.assertEquals(Command.SELECT, newSaveState.getCommand(new KeyStroke(KeyType.Enter)));
        Assertions.assertEquals(Command.BACKSPACE, newSaveState.getCommand(new KeyStroke(KeyType.Backspace)));
        Assertions.assertEquals(Command.CLOSE_GAME, newSaveState.getCommand(new KeyStroke(KeyType.Escape)));
        Assertions.assertEquals(Command.FORCE_CLOSE_GAME, newSaveState.getCommand(new KeyStroke(KeyType.EOF)));
    }

    @Test
    void testGetControllerAndViewer_Types() {
        // Verifica se as instâncias criadas são as corretas
        Assertions.assertTrue(newSaveState.getController() instanceof NewSaveController);
        Assertions.assertNotNull(newSaveState.getViewer());
    }

    @Test
    void testGetCommand_CharacterInteraction() {
        // Este teste verifica se o método onCharTyped é chamado no controller
        // Como o teu getController() faz "new", para testar a interação pura,
        // o ideal seria que o State guardasse o controller numa variável (como no PlayingState)

        KeyStroke key = new KeyStroke('a', false, false);

        // Verificamos que para caracteres, o comando retornado é NONE
        // (porque a lógica é processada internamente pelo onCharTyped)
        Assertions.assertEquals(Command.NONE, newSaveState.getCommand(key));
    }
}