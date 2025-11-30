package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.NPC;
import model.elements.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class NPCViewerTest {

    private NPC npc;
    private Sprite sprite;
    private TextGraphics textGraphics;
    private NPCViewer npcViewer;

    @BeforeEach
    void setup() {
        npc = new NPC(4, 6, "Super-man");

        sprite = npc.getSprite();

        textGraphics = mock(TextGraphics.class);
        npcViewer = new NPCViewer();
    }

    @Test
    void testDraw() {
        npcViewer.draw(npc, textGraphics);

        verify(textGraphics).setForegroundColor(sprite.getColor());
        verify(textGraphics).putString(
                new TerminalPosition(4, 6),
                sprite.getSymbol()
        );
        verify(textGraphics).clearModifiers();
    }

    @Test
    void testDrawBold() {
        sprite.setBold(true);

        npcViewer.draw(npc, textGraphics);

        verify(textGraphics).enableModifiers(SGR.BOLD);
        verify(textGraphics).clearModifiers();
    }

    @Test
    void testDrawItalic() {
        sprite.setItalic(true);

        npcViewer.draw(npc, textGraphics);

        verify(textGraphics).enableModifiers(SGR.ITALIC);
        verify(textGraphics).clearModifiers();
    }

    @Test
    void testDrawBoldAndItalic() {
        sprite.setBold(true);
        sprite.setItalic(true);

        npcViewer.draw(npc, textGraphics);

        verify(textGraphics).enableModifiers(SGR.BOLD);
        verify(textGraphics).enableModifiers(SGR.ITALIC);
        verify(textGraphics).clearModifiers();
    }
}
