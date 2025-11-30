//import model.World.Room;
//import com.googlecode.lanterna.graphics.TextGraphics;
//import com.googlecode.lanterna.TextColor;
//import com.googlecode.lanterna.TerminalPosition;
//import com.googlecode.lanterna.TerminalSize;
//import model.elements.obstacles.Wall;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import static org.mockito.Mockito.*;
//
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class RoomTest {
//
//    private Room room;
//    private int width = 10;
//    private int height = 5;
//    private TextGraphics graphics;
//
//    @BeforeEach
//    void setup() {
//        room = new Room(width, height);
//        graphics = mock(TextGraphics.class);
//    }
//
//    @Test
//    void testRoomDimensions() {
//        assertEquals(width, room.getWidth());
//        assertEquals(height, room.getHeight());
//    }
//
//    @Test
//    void testWallsCreated() {
//        // verifica se as paredes foram criadas corretamente
//        // 2*width (top+bottom) + 2*(height-2) (laterais)
//        int expectedWalls = 2 * width + 2 * (height - 2);
//        assertEquals(expectedWalls, room.getWalls().size());
//    }
//
//    @Test
//    void testIsPositionFree() {
//        // canto superior esquerdo tem parede
//        assertFalse(room.isPositionFree(0, 0));
//
//        // canto inferior direito tem parede
//        assertFalse(room.isPositionFree(width - 1, height - 1));
//
//        // posição interna livre
//        assertTrue(room.isPositionFree(1, 1));
//    }
//
//    @Test
//    void testDraw() {
//        room.draw(graphics);
//
//        // verifica se o fundo branco foi chamado
//        verify(graphics).setBackgroundColor(any(TextColor.class));
//        verify(graphics).fillRectangle(eq(new TerminalPosition(0, 0)), eq(new TerminalSize(width, height)), eq(' '));
//
//        // cada parede chama draw em graphics
//        for (Wall wall : room.getWalls()) {
//            verify(graphics, atLeastOnce()).putString(eq(new TerminalPosition(wall.getPosition().getX(), wall.getPosition().getY())), anyString());
//
//        }
//    }
//}
