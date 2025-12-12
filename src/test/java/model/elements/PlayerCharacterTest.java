package model.elements;

import com.googlecode.lanterna.TextColor;
import model.world.Room;
import model.enums.Command;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerCharacterTest {

    private PlayerCharacter player;
    private Room room;
//    private TextGraphics graphics;

    @BeforeEach
    void setup() {
        player = new PlayerCharacter(10, 10);
        room = mock(Room.class);
//        graphics = mock(TextGraphics.class);
    }

    @Test
    void testSprite() {
        assertEquals("⦻", player.getSprite().getSymbol());
        TextColor.RGB color = (TextColor.RGB) player.getSprite().getColor();
        assertEquals(255, color.getRed());
        assertEquals(255, color.getGreen());
        assertEquals(255, color.getBlue());
    }

    @Test
    void testMoveUp() {
        var pos = player.moveUp();
        assertEquals(10, pos.getX());
        assertEquals(9, pos.getY());
    }

    @Test
    void testMoveDown() {
        var pos = player.moveDown();
        assertEquals(10, pos.getX());
        assertEquals(11, pos.getY());
    }

    @Test
    void testMoveLeft() {
        var pos = player.moveLeft();
        assertEquals(9, pos.getX());
        assertEquals(10, pos.getY());
    }

    @Test
    void testMoveRight() {
        var pos = player.moveRight();
        assertEquals(11, pos.getX());
        assertEquals(10, pos.getY());
    }

    @Test
    void testUpdate() {
        var pos = player.getPosition();
        player.update(Command.UP, room);
        player.update(Command.DOWN, room);
        player.update(Command.LEFT, room);
        player.update(Command.RIGHT, room);
        assertEquals(pos, player.getPosition());
    }

    @Test
    void testUpdateMovesIfFree() {
        when(room.isPositionFree(10, 9)).thenReturn(true);
        player.update(Command.UP, room);
        assertEquals(10, player.getPosition().getX());
        assertEquals(9, player.getPosition().getY());
    }

    @Test
    void testUpdateDoesNotMoveIfBlocked() {
        when(room.isPositionFree(10, 9)).thenReturn(false);
        player.update(Command.UP, room);
        assertEquals(10, player.getPosition().getX());
        assertEquals(10, player.getPosition().getY());
    }

//    @Test
//    void testDraw() {
//        // Preparar sprite para teste
//        player.getSprite().setBold(true);
//        player.getSprite().setItalic(true);
//        player.getSprite().setColor(null); // pode ser TextColor.ANSI.WHITE
//
//        player.draw(graphics);
//
//        // Verifica chamadas ao graphics
//        verify(graphics, times(1)).setForegroundColor(player.getSprite().getColor());
//        verify(graphics, times(1)).enableModifiers(SGR.BOLD);
//        verify(graphics, times(1)).enableModifiers(SGR.ITALIC);
//        verify(graphics, times(1)).putString(new TerminalPosition(player.getPosition().getX(), player.getPosition().getY()), player.getSprite().getSymbol());
//        verify(graphics, times(1)).clearModifiers();
//    }
}

