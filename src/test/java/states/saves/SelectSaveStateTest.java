package states.saves;

import controller.Controller;
import controller.saves.SelectSaveController;
import model.menus.saves.SelectSave;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class SelectSaveStateTest {

    private SelectSaveState selectSaveState;
    private SelectSave mockSelectSave;

    @BeforeEach
    void setUp() {
        // Mock do modelo SelectSave
        mockSelectSave = Mockito.mock(SelectSave.class);
        selectSaveState = new SelectSaveState(mockSelectSave);
    }

    @Test
    void testGetController_ReturnsCorrectInstance() {
        // Act
        Controller<SelectSave> controller = selectSaveState.getController();

        // Assert
        Assertions.assertNotNull(controller, "O controller não deve ser nulo");
        Assertions.assertTrue(controller instanceof SelectSaveController,
                "O controller deve ser uma instância de SelectSaveController");
    }

    @Test
    void testGetModel_ReturnsCorrectModel() {
        // Verifica se o modelo passado no construtor é o que está a ser retornado
        Assertions.assertEquals(mockSelectSave, selectSaveState.getModel(),
                "O modelo retornado deve ser o mock injetado no setUp");
    }
}