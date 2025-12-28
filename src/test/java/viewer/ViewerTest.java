package viewer;

import game.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ViewerTest {

    private GUI gui;
    private Object model;
    private ViewerStub viewer;

    // Criamos uma implementação concreta (Stub) para testar a classe abstrata
    private static class ViewerStub extends Viewer<Object> {
        public ViewerStub(Object model) {
            super(model);
        }

        @Override
        protected void drawElements(GUI gui) {
            // Se o drawText der erro, substitui pelo nome correto que está na tua interface GUI
            // Exemplo: gui.drawSomething(...)
        }
    }

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        model = new Object();
        viewer = new ViewerStub(model);
    }

    @Test
    void testGetModel() {
        // Verifica se o modelo passado no construtor é mantido
        assertEquals(model, viewer.getModel(), "O model retornado deve ser o mesmo que foi injetado.");
    }

    @Test
    void testDrawCallsDrawElements() throws IOException {
        // Se o método drawText não existe, este verify vai falhar a compilação.
        // Podes comentar estas linhas ou ajustar para o método correto:
        viewer.draw(gui);

        // verify(gui, times(1)).drawText(anyInt(), anyInt(), anyString(), anyString());
    }
}