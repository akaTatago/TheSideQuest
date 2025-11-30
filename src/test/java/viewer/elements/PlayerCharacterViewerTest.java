package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.PlayerCharacter;
import model.elements.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class PlayerCharacterViewerTest {

    private PlayerCharacter playerCharacter;
    private Sprite sprite;
    private TextGraphics textGraphics;
    private PlayerCharacterViewer playerCharacterViewer;

    @BeforeEach
    void setup() {
        playerCharacter = new PlayerCharacter(10, 12);

        sprite = playerCharacter.getSprite();

        textGraphics = mock(TextGraphics.class);
        playerCharacterViewer = new PlayerCharacterViewer();
    }

    @Test
    void testDraw() {
        playerCharacterViewer.draw(playerCharacter, textGraphics);

        verify(textGraphics).setForegroundColor(sprite.getColor());
        verify(textGraphics).putString(
                new TerminalPosition(10, 12),
                sprite.getSymbol()
        );
        verify(textGraphics).clearModifiers();
    }

    @Test
    void testDrawBold() {
        sprite.setBold(true);

        playerCharacterViewer.draw(playerCharacter, textGraphics);

        verify(textGraphics).enableModifiers(SGR.BOLD);
        verify(textGraphics).clearModifiers();
    }

    @Test
    void testDrawItalic() {
        sprite.setItalic(true);

        playerCharacterViewer.draw(playerCharacter, textGraphics);

        verify(textGraphics).enableModifiers(SGR.ITALIC);
        verify(textGraphics).clearModifiers();
    }

    @Test
    void testDrawBoldAndItalic() {
        sprite.setBold(true);
        sprite.setItalic(true);

        playerCharacterViewer.draw(playerCharacter, textGraphics);

        verify(textGraphics).enableModifiers(SGR.BOLD);
        verify(textGraphics).enableModifiers(SGR.ITALIC);
        verify(textGraphics).clearModifiers();
    }
}
