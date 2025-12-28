package game;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GUITest {

    @Mock
    private Screen screenMock;

    private GUI gui;

    @BeforeEach
    void setUp() throws NoSuchFieldException, IllegalAccessException {

        gui = new GUI();


        Field screenField = GUI.class.getDeclaredField("screen");


        screenField.setAccessible(true);


        screenField.set(gui, screenMock);
    }

    @AfterEach
    void tearDown() {

    }

    @Test
    void testClear() {
        gui.clear();
        verify(screenMock).clear();
    }

    @Test
    void testRefresh() throws IOException {
        gui.refresh();
        verify(screenMock).refresh();
    }

    @Test
    void testClose() throws IOException {
        gui.close();
        verify(screenMock).close();
    }

    @Test
    void testGetDimensions() {

        assertEquals(120, gui.getColumns());
        assertEquals(48, gui.getRows());
    }

    @Test
    void testGetNextAction() throws IOException {

        KeyStroke expectedKey = new KeyStroke(KeyType.Enter);
        when(screenMock.pollInput()).thenReturn(expectedKey);


        KeyStroke result = gui.getNextAction();


        assertEquals(expectedKey, result);
        verify(screenMock).pollInput();
    }
}