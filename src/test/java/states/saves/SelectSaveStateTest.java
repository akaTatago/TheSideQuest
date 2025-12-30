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

        mockSelectSave = Mockito.mock(SelectSave.class);
        selectSaveState = new SelectSaveState(mockSelectSave);
    }

    @Test
    void testGetController_ReturnsCorrectInstance() {

        Controller<SelectSave> controller = selectSaveState.getController();


        Assertions.assertNotNull(controller, "Controller must NOT be null");
        Assertions.assertTrue(controller instanceof SelectSaveController,
                "Must return an instance of SelectSaveController");
    }

    @Test
    void testGetModel_ReturnsCorrectModel() {

        Assertions.assertEquals(mockSelectSave, selectSaveState.getModel());
    }
}