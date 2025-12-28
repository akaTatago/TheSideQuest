package states.saves;

import controller.Controller;
import controller.saves.SaveBeforeMenuController;
import model.menus.saves.SaveBeforeMenu;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class SaveBeforeMenuStateTest {

    private SaveBeforeMenuState state;
    private SaveBeforeMenu mockModel;

    @BeforeEach
    void setUp() {
        mockModel = Mockito.mock(SaveBeforeMenu.class);
        state = new SaveBeforeMenuState(mockModel);
    }

    @Test
    void testGetController() {

        Controller<SaveBeforeMenu> controller = state.getController();


        Assertions.assertNotNull(controller);
        Assertions.assertTrue(controller instanceof SaveBeforeMenuController,
                "Deve retornar uma instância de SaveBeforeMenuController");
    }

    @Test
    void testGetModel() {

        Assertions.assertEquals(mockModel, state.getModel());
    }
}