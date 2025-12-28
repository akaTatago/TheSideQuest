package viewer.elements;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.item.Item;
import model.world.elements.Sprite;
import model.world.elements.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ItemViewerTest {
    private ItemViewer viewer;
    private Item mockItem;
    private TextGraphics mockTg;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        viewer = new ItemViewer();
        mockItem = mock(Item.class);
        mockTg = mock(TextGraphics.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);

        // 1. Configurar Sprite do Item
        when(mockItem.getSprite()).thenReturn(mockSprite);
        when(mockSprite.getColor()).thenReturn(TextColor.ANSI.CYAN);
        when(mockSprite.getSymbol()).thenReturn("I");

        // 2. Configurar Posição do Item
        when(mockItem.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getX()).thenReturn(5);
        when(mockPosition.getY()).thenReturn(10);
    }

    @Test
    void testDraw_ItemSuccessfully() {
        // Act
        viewer.draw(mockItem, mockTg);

        // Assert: Verifica se a cor foi definida corretamente
        verify(mockTg).setForegroundColor(TextColor.ANSI.CYAN);

        // Assert: Verifica se a posição e o símbolo foram passados ao putString
        // Nota: O código cria um 'new TerminalPosition(5, 10)'
        verify(mockTg).putString(eq(new TerminalPosition(5, 10)), eq("I"));
    }
}