package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.Position;
import model.world.elements.Sprite;
import model.world.elements.npc.NPC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class NPCViewerTest {
    private NPCViewer viewer;
    private NPC mockNpc;
    private TextGraphics mockTg;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        viewer = new NPCViewer();
        mockNpc = mock(NPC.class);
        mockTg = mock(TextGraphics.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);

        // Configuração das dependências para evitar NullPointerException
        when(mockNpc.getSprite()).thenReturn(mockSprite);
        when(mockNpc.getPosition()).thenReturn(mockPosition);

        // Dados padrão do NPC
        when(mockPosition.getX()).thenReturn(15);
        when(mockPosition.getY()).thenReturn(20);
        when(mockSprite.getColor()).thenReturn(TextColor.ANSI.BLUE);
        when(mockSprite.getSymbol()).thenReturn("N");
    }

    @Test
    void testDraw_BasicNPC() {
        // NPC sem estilos especiais
        when(mockSprite.isBold()).thenReturn(false);
        when(mockSprite.isItalic()).thenReturn(false);

        viewer.draw(mockNpc, mockTg);

        verify(mockTg).setForegroundColor(TextColor.ANSI.BLUE);
        verify(mockTg).putString(new TerminalPosition(15, 20), "N");
        verify(mockTg).clearModifiers();
        // Garante que não ativou modificadores desnecessários
        verify(mockTg, never()).enableModifiers(any());
    }

    @Test
    void testDraw_StyledNPC() {
        // NPC com Bold e Italic
        when(mockSprite.isBold()).thenReturn(true);
        when(mockSprite.isItalic()).thenReturn(true);

        viewer.draw(mockNpc, mockTg);

        verify(mockTg).enableModifiers(SGR.BOLD);
        verify(mockTg).enableModifiers(SGR.ITALIC);
        verify(mockTg).putString(any(TerminalPosition.class), eq("N"));
        verify(mockTg).clearModifiers();
    }
}