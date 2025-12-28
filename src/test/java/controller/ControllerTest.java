package controller;

import game.Game;
import model.enums.Command;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ControllerTest {


    static class ControllerStub extends Controller<String> {
        public ControllerStub(String model) {
            super(model);
        }

        @Override
        public void update(Game game, Command command) {

        }
    }

    @Test
    void testControllerStoresAndRetrievesModel() {

        String modelData = "Meu Modelo de Teste";


        ControllerStub controller = new ControllerStub(modelData);


        assertEquals(modelData, controller.getModel());
    }

    @Test
    void testControllerWithNullModel() {

        ControllerStub controller = new ControllerStub(null);

        assertNull(controller.getModel());
    }
}