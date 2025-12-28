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


    private static class ViewerStub extends Viewer<Object> {
        public ViewerStub(Object model) {
            super(model);
        }

        @Override
        protected void drawElements(GUI gui) {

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

        assertEquals(model, viewer.getModel(), "O model retornado deve ser o mesmo que foi injetado.");
    }

    @Test
    void testDrawCallsDrawElements() throws IOException {

        viewer.draw(gui);


    }
}