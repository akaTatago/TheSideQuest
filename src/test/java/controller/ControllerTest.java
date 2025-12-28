package controller;

import game.Game;
import model.enums.Command;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ControllerTest {

    // 1. Criamos uma implementação concreta "dummy" apenas para o teste.
    // Usamos 'String' como o tipo genérico <T> para simplificar.
    static class ControllerStub extends Controller<String> {
        public ControllerStub(String model) {
            super(model);
        }

        @Override
        public void update(Game game, Command command) {
            // Não precisamos de implementar lógica aqui para testar o getModel
        }
    }

    @Test
    void testControllerStoresAndRetrievesModel() {
        // Arrange
        String modelData = "Meu Modelo de Teste";

        // Act
        ControllerStub controller = new ControllerStub(modelData);

        // Assert
        assertEquals(modelData, controller.getModel());
    }

    @Test
    void testControllerWithNullModel() {
        // Verifica se a classe aceita null (comportamento padrão Java)
        ControllerStub controller = new ControllerStub(null);

        assertNull(controller.getModel());
    }
}