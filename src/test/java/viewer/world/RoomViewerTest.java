package viewer.world;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.Room;
import model.world.elements.enemy.Enemy;
import org.junit.jupiter.api.Test;
import java.util.Collections;
import static org.mockito.Mockito.*;

class RoomViewerTest {

    @Test
    void testDrawBackground() {
        // 1. Criar os Mocks
        Room mockRoom = mock(Room.class);
        TextGraphics mockGraphics = mock(TextGraphics.class);

        // 2. Definir o comportamento do Mock
        when(mockRoom.getWidth()).thenReturn(10);
        when(mockRoom.getHeight()).thenReturn(10);
        // Garantir que as listas não são nulas para evitar NullPointerException
        when(mockRoom.getObstacles()).thenReturn(Collections.emptyList());
        when(mockRoom.getItems()).thenReturn(Collections.emptyList());
        when(mockRoom.getEnemies()).thenReturn(Collections.emptyList());
        when(mockRoom.getNPC()).thenReturn(Collections.emptyList());

        // 3. Executar
        RoomViewer roomViewer = new RoomViewer(mockRoom);
        roomViewer.draw(mockGraphics);

        // 4. Verificar se o fundo foi desenhado (esta parte deve funcionar sempre)
        verify(mockGraphics).setBackgroundColor(any(TextColor.class));
        verify(mockGraphics).fillRectangle(any(TerminalPosition.class), any(TerminalSize.class), eq(' '));
    }
}