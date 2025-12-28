package viewer.elements.obstacles;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.Position;
import model.world.elements.Sprite;
import model.world.elements.obstacles.Obstacle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ObstacleViewerTest {
    private ObstacleViewer<Obstacle> viewer;
    private Obstacle mockObstacle;
    private TextGraphics mockTg;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        viewer = new ObstacleViewer<>();
        mockObstacle = mock(Obstacle.class);
        mockTg = mock(TextGraphics.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);

        when(mockObstacle.getSprite()).thenReturn(mockSprite);
        when(mockObstacle.getPosition()).thenReturn(mockPosition);


        when(mockSprite.getColor()).thenReturn(TextColor.ANSI.GREEN);
        when(mockSprite.getSymbol()).thenReturn("#");
        when(mockPosition.getX()).thenReturn(7);
        when(mockPosition.getY()).thenReturn(8);
    }

    @Test
    void testDraw_ObstacleRendering() {

        viewer.draw(mockObstacle, mockTg);

        verify(mockTg).setForegroundColor(TextColor.ANSI.GREEN);


        verify(mockTg).enableModifiers(SGR.BOLD);

        verify(mockTg).putString(new TerminalPosition(7, 8), "#");


        verify(mockTg).clearModifiers();
    }
}