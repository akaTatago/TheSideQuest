package viewer;

import model.GUI;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ViewerTest {
    static class TestViewer extends Viewer<String> {
        boolean drawElementsCalled = false;

        TestViewer(String model) {
            super(model);
        }

        @Override
        protected void drawElements(GUI gui) {
            drawElementsCalled = true;
        }
    }

    @Test
    void testGetModel() {
        TestViewer viewer = new TestViewer("TestModel");

        assertEquals("TestModel", viewer.getModel());
    }

    @Test
    void testDrawClearRefresh() throws IOException {
        GUI gui = mock(GUI.class);
        TestViewer viewer = new TestViewer("TestModel");

        viewer.draw(gui);
        verify(gui).clear();
        verify(gui).refresh();

        assertTrue(viewer.drawElementsCalled);
    }
}
