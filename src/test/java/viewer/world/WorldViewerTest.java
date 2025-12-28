package viewer.world;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.world.Room;
import model.world.World;
import model.world.elements.Position;
import model.world.elements.Sprite;
import model.world.elements.player.PlayerCharacter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;

import static org.mockito.Mockito.*;

class WorldViewerTest {
    private WorldViewer worldViewer;
    private World mockWorld;
    private GUI mockGui;
    private TextGraphics mockGraphics;

    @BeforeEach
    void setUp() {

        mockWorld = mock(World.class);
        mockGui = mock(GUI.class);
        Screen mockScreen = mock(Screen.class);
        mockGraphics = mock(TextGraphics.class);
        Room mockRoom = mock(Room.class);
        PlayerCharacter mockPlayer = mock(PlayerCharacter.class);
        Position mockPosition = mock(Position.class);


        Sprite mockSprite = mock(Sprite.class);
        when(mockPlayer.getSprite()).thenReturn(mockSprite);
        when(mockSprite.getColor()).thenReturn(TextColor.Factory.fromString("#FFFFFF"));


        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockGraphics);


        when(mockWorld.getCurrentRoom()).thenReturn(mockRoom);
        when(mockWorld.getPlayer()).thenReturn(mockPlayer);
        when(mockWorld.getCurrentAttack()).thenReturn(null);


        when(mockRoom.getWidth()).thenReturn(10);
        when(mockRoom.getHeight()).thenReturn(10);
        when(mockRoom.getObstacles()).thenReturn(Collections.emptyList());
        when(mockRoom.getItems()).thenReturn(Collections.emptyList());
        when(mockRoom.getEnemies()).thenReturn(Collections.emptyList());
        when(mockRoom.getNPC()).thenReturn(Collections.emptyList());

        when(mockPlayer.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getX()).thenReturn(10);
        when(mockPosition.getY()).thenReturn(10);

        worldViewer = new WorldViewer(mockWorld);
    }

    @Test
    void testDrawElementsRunsWithoutError() {

        worldViewer.drawElements(mockGui);

        verify(mockWorld, atLeastOnce()).getCurrentRoom();
        verify(mockWorld, atLeastOnce()).getPlayer();
    }
}