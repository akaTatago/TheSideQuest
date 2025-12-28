package viewer.elements.obstacles;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.Position;
import model.world.elements.Sprite;
import model.world.elements.obstacles.LockedDoor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class LockedDoorViewerTest {
    private LockedDoorViewer viewer;
    private LockedDoor mockDoor;
    private TextGraphics mockTg;
    private Sprite mockSpriteClosed;
    private Sprite mockSpriteOpened;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        viewer = new LockedDoorViewer();
        mockDoor = mock(LockedDoor.class);
        mockTg = mock(TextGraphics.class);
        mockSpriteClosed = mock(Sprite.class);
        mockSpriteOpened = mock(Sprite.class);
        mockPosition = mock(Position.class);

        // Configuração básica comum
        when(mockDoor.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getX()).thenReturn(10);
        when(mockPosition.getY()).thenReturn(10);

        when(mockDoor.getSprite()).thenReturn(mockSpriteClosed);
        when(mockDoor.getSpriteOpened()).thenReturn(mockSpriteOpened);

        // Cores e símbolos distintos para facilitar o teste
        when(mockSpriteClosed.getColor()).thenReturn(TextColor.ANSI.RED);
        when(mockSpriteClosed.getSymbol()).thenReturn("D");

        when(mockSpriteOpened.getSymbol()).thenReturn("/");
    }

    @Test
    void testDraw_LockedDoorClosed() {
        // Porta FECHADA
        when(mockDoor.isOpen()).thenReturn(false);
        when(mockSpriteClosed.isBold()).thenReturn(true);

        viewer.draw(mockDoor, mockTg);

        // Deve usar a cor do sprite principal (fechado)
        verify(mockTg).setForegroundColor(TextColor.ANSI.RED);
        verify(mockTg).enableModifiers(SGR.BOLD);
        verify(mockTg).putString(new TerminalPosition(10, 10), "D");
        verify(mockTg).clearModifiers();
    }

    @Test
    void testDraw_LockedDoorOpened() {
        // Porta ABERTA
        when(mockDoor.isOpen()).thenReturn(true);
        when(mockSpriteOpened.isBold()).thenReturn(false);
        when(mockSpriteOpened.isItalic()).thenReturn(true);

        viewer.draw(mockDoor, mockTg);

        // Deve usar o símbolo do sprite aberto
        verify(mockTg).enableModifiers(SGR.ITALIC);
        verify(mockTg).putString(new TerminalPosition(10, 10), "/");
        verify(mockTg).clearModifiers();
    }
}