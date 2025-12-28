package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.enemy.Enemy;
import model.world.elements.Sprite;
import model.world.elements.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class EnemyViewerTest {
    private EnemyViewer viewer;
    private Enemy mockEnemy;
    private TextGraphics mockTg;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        viewer = new EnemyViewer();
        mockEnemy = mock(Enemy.class);
        mockTg = mock(TextGraphics.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);

        // 1. Configurar Sprite (para evitar NullPointerException nas cores e símbolos)
        when(mockEnemy.getSprite()).thenReturn(mockSprite);
        when(mockSprite.getColor()).thenReturn(TextColor.ANSI.RED);
        when(mockSprite.getSymbol()).thenReturn("E");

        // 2. Configurar Posição
        when(mockEnemy.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getX()).thenReturn(10);
        when(mockPosition.getY()).thenReturn(5);
    }

    @Test
    void testDraw_BasicEnemy() {
        // Configurar um inimigo normal (sem bold/italic)
        when(mockSprite.isBold()).thenReturn(false);
        when(mockSprite.isItalic()).thenReturn(false);

        // Act
        viewer.draw(mockEnemy, mockTg);

        // Assert
        verify(mockTg).setForegroundColor(TextColor.ANSI.RED);
        verify(mockTg).putString(new TerminalPosition(10, 5), "E");
        verify(mockTg).clearModifiers();
    }

    @Test
    void testDraw_BoldAndItalicEnemy() {
        // Configurar um inimigo com modificadores visuais
        when(mockSprite.isBold()).thenReturn(true);
        when(mockSprite.isItalic()).thenReturn(true);

        // Act
        viewer.draw(mockEnemy, mockTg);

        // Assert: Verifica se ativou ambos os modificadores
        verify(mockTg).enableModifiers(SGR.BOLD);
        verify(mockTg).enableModifiers(SGR.ITALIC);
        verify(mockTg).clearModifiers();
    }
}