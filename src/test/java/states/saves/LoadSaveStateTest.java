package states.saves;

import controller.Controller;
import controller.saves.LoadSaveController;
import model.menus.saves.LoadSave;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class LoadSaveStateTest {

    private LoadSaveState loadSaveState;
    private LoadSave mockLoadSave;

    @BeforeEach
    void setUp() {

        mockLoadSave = Mockito.mock(LoadSave.class);
        loadSaveState = new LoadSaveState(mockLoadSave);
    }

    @Test
    void testGetController_ReturnsCorrectType() {

        Controller<LoadSave> controller = loadSaveState.getController();


        Assertions.assertNotNull(controller, "O controller não deve ser nulo");
        Assertions.assertTrue(controller instanceof LoadSaveController,
                "Deve retornar uma instância de LoadSaveController");
    }

    @Test
    void testGetModel_ReturnsCorrectModel() {

        Assertions.assertEquals(mockLoadSave, loadSaveState.getModel(),
                "O modelo retornado deve ser o que foi passado no construtor");
    }
}