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
        // 1. Criamos a GUI real (isto vai abrir a janela do terminal brevemente)
        gui = new GUI();

        // 2. Usamos REFLECTION para injetar o mock à força
        // Vamos buscar o campo privado "screen" dentro da classe GUI
        Field screenField = GUI.class.getDeclaredField("screen");

        // Tornamo-lo acessível (removemos a proteção do 'private')
        screenField.setAccessible(true);

        // Trocamos o screen real pelo nosso screenMock dentro do objeto gui
        screenField.set(gui, screenMock);
    }

    @AfterEach
    void tearDown() {
        // Tenta fechar a janela real caso ela tenha ficado aberta
        // Nota: Como substituímos o screen pelo mock, o gui.close() vai fechar o mock.
        // Se a janela real persistir, o sistema operativo fecha-a quando o processo Java terminar.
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
        // Testamos os valores padrão definidos no construtor
        assertEquals(120, gui.getColumns());
        assertEquals(48, gui.getRows());
    }

    @Test
    void testGetNextAction() throws IOException {
        // Arrange
        KeyStroke expectedKey = new KeyStroke(KeyType.Enter);
        when(screenMock.pollInput()).thenReturn(expectedKey);

        // Act
        KeyStroke result = gui.getNextAction();

        // Assert
        assertEquals(expectedKey, result);
        verify(screenMock).pollInput();
    }
}