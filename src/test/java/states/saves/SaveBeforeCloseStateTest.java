package states.saves;

import controller.Controller;
import controller.saves.SaveBeforeCloseController;
import model.menus.saves.SaveBeforeClose;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class SaveBeforeCloseStateTest {

    private SaveBeforeCloseState saveBeforeCloseState;
    private SaveBeforeClose mockModel;

    @BeforeEach
    void setUp() {
        // Mock do modelo necessário para o estado
        mockModel = Mockito.mock(SaveBeforeClose.class);
        saveBeforeCloseState = new SaveBeforeCloseState(mockModel);
    }

    @Test
    void testGetController_ReturnsCorrectType() {
        // Act
        Controller<SaveBeforeClose> controller = saveBeforeCloseState.getController();

        // Assert
        Assertions.assertNotNull(controller, "O controller não deve ser nulo");
        Assertions.assertTrue(controller instanceof SaveBeforeCloseController,
                "Deve retornar uma instância de SaveBeforeCloseController");
    }

    @Test
    void testGetModel_Consistency() {
        // Verifica se o modelo passado no construtor é o mesmo que o estado mantém
        Assertions.assertEquals(mockModel, saveBeforeCloseState.getModel());
    }
}