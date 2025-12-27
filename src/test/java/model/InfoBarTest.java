package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InfoBarTest {

    @Test
    void testConstructorAndGetters() {
        // Arrange & Act
        // Criamos a InfoBar com 100 de vida e uma quest específica
        InfoBar infoBar = new InfoBar(100, "Kill the Dragon");

        // Assert
        // Verificamos se os valores foram guardados corretamente
        assertEquals(100, infoBar.getHealth());
        assertEquals("Kill the Dragon", infoBar.getQuest());
    }

    @Test
    void testSetters() {
        // Arrange
        InfoBar infoBar = new InfoBar(50, "Initial Quest");

        // Act
        // Mudamos os valores usando os setters
        infoBar.setHealth(80);
        infoBar.setQuest("Find the Key");

        // Assert
        // Verificamos se os valores foram atualizados
        assertEquals(80, infoBar.getHealth());
        assertEquals("Find the Key", infoBar.getQuest());
    }
}