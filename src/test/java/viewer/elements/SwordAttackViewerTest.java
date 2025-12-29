package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.Position;
import model.world.elements.player.PlayerCharacter;
import model.world.elements.player.SwordAttack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.mockito.Mockito.*;

class SwordAttackViewerTest {
    private SwordAttackViewer viewer;
    private SwordAttack mockAttack;
    private PlayerCharacter mockPlayer;
    private TextGraphics mockTg;

    @BeforeEach
    void setUp() {
        viewer = new SwordAttackViewer();
        mockAttack = mock(SwordAttack.class);
        mockPlayer = mock(PlayerCharacter.class);
        mockTg = mock(TextGraphics.class);


        Position playerPos = new Position(10, 10);
        when(mockPlayer.getPosition()).thenReturn(playerPos);
    }

    @Test
    void testDraw_SwordAttackDirections() {

        Position horizontalPos = new Position(11, 10); // dx=1, dy=0
        Position verticalPos = new Position(10, 9);   // dx=0, dy=-1

        when(mockAttack.getAffectedPositions()).thenReturn(Arrays.asList(horizontalPos, verticalPos));


        viewer.draw(mockAttack, mockPlayer, mockTg);


        verify(mockTg).setForegroundColor(TextColor.Factory.fromString("#DC322F"));
        verify(mockTg).enableModifiers(SGR.BOLD);

        verify(mockTg).putString(eq(new TerminalPosition(11, 10)), eq("-"));

        verify(mockTg).putString(eq(new TerminalPosition(10, 9)), eq("|"));

        verify(mockTg).clearModifiers();
    }
}