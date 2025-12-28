package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.Position;
import model.world.elements.Sprite;
import model.world.elements.player.PlayerCharacter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class PlayerCharacterViewerTest {
    private PlayerCharacterViewer viewer;
    private PlayerCharacter mockPlayer;
    private TextGraphics mockTg;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        viewer = new PlayerCharacterViewer();
        mockPlayer = mock(PlayerCharacter.class);
        mockTg = mock(TextGraphics.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);

        // Configuração das dependências
        when(mockPlayer.getSprite()).thenReturn(mockSprite);
        when(mockPlayer.getPosition()).thenReturn(mockPosition);

        // Dados padrão do Jogador
        when(mockPosition.getX()).thenReturn(5);
        when(mockPosition.getY()).thenReturn(5);
        when(mockSprite.getColor()).thenReturn(TextColor.ANSI.WHITE);
        when(mockSprite.getSymbol()).thenReturn("@");
    }

    @Test
    void testDraw_PlayerNormal() {
        when(mockSprite.isBold()).thenReturn(false);
        when(mockSprite.isItalic()).thenReturn(false);

        viewer.draw(mockPlayer, mockTg);

        verify(mockTg).setForegroundColor(TextColor.ANSI.WHITE);
        verify(mockTg).putString(new TerminalPosition(5, 5), "@");
        verify(mockTg).clearModifiers();
    }

    @Test
    void testDraw_PlayerBold() {
        // Testa se o modificador BOLD é aplicado corretamente
        when(mockSprite.isBold()).thenReturn(true);
        when(mockSprite.isItalic()).thenReturn(false);

        viewer.draw(mockPlayer, mockTg);

        verify(mockTg).enableModifiers(SGR.BOLD);
        verify(mockTg, never()).enableModifiers(SGR.ITALIC);
        verify(mockTg).clearModifiers();
    }
}