import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class WallTest {

    private Wall wall;
    private TextGraphics graphics;

    @BeforeEach
    void setup() {
        wall = new Wall(5, 10); // exemplo de posição
        graphics = mock(TextGraphics.class);
    }

    @Test
    void testDraw() {
        wall.draw(graphics);

        // verifica se setForegroundColor foi chamado com a cor correta
        verify(graphics).setForegroundColor(TextColor.Factory.fromString("#FF0000"));

        // verifica se o negrito foi ativado
        verify(graphics).enableModifiers(SGR.BOLD);

        // verifica se o putString foi chamado na posição correta
        verify(graphics).putString(eq(new TerminalPosition(5, 10)), eq("█"));
    }
}
