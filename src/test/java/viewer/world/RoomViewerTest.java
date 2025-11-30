package viewer.world;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class RoomViewerTest {

    private Room room;
    private TextGraphics textGraphics;
    private RoomViewer roomViewer;

    @BeforeEach
    void setup() {
        room = new Room(5, 4);
        textGraphics = mock(TextGraphics.class);
        roomViewer = new RoomViewer(room);
    }

    @Test
    void testDraw() {
        roomViewer.draw(textGraphics);

        verify(textGraphics).setBackgroundColor(
                TextColor.Factory.fromString("#FFFFFF")
        );

        verify(textGraphics).fillRectangle(
                eq(new TerminalPosition(0, 0)),
                eq(new TerminalSize(5, 4)),
                eq(' ')
        );
    }

    @Test
    void testDrawWalls() {
        roomViewer.draw(textGraphics);

        int expectedWalls = room.getWalls().size();

        verify(textGraphics, atLeast(expectedWalls))
                .putString(any(TerminalPosition.class), anyString());
    }
}
