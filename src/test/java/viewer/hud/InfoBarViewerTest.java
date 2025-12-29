package viewer.hud;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.InfoBar;
import model.quests.Quest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class InfoBarViewerTest {
    private InfoBar infoBarMock;
    private GUI guiMock;
    private Screen screenMock;
    private TextGraphics textGraphicsMock;
    private InfoBarViewer viewer;

    private final int START_ROW = 40;
    private final int WIDTH = 120;
    private final int HEIGHT = 5;

    @BeforeEach
    void setUp() {
        infoBarMock = mock(InfoBar.class);
        guiMock = mock(GUI.class);
        screenMock = mock(Screen.class);
        textGraphicsMock = mock(TextGraphics.class);


        when(guiMock.getScreen()).thenReturn(screenMock);
        when(screenMock.newTextGraphics()).thenReturn(textGraphicsMock);

        viewer = new InfoBarViewer(infoBarMock, START_ROW, WIDTH, HEIGHT);
    }

    @Test
    void testDrawBasicInfo() {

        when(infoBarMock.getHealth()).thenReturn(80);
        when(infoBarMock.getQuest()).thenReturn(null);
        when(infoBarMock.hasLongSword()).thenReturn(false);

        viewer.drawElements(guiMock);

        verify(textGraphicsMock).setBackgroundColor(TextColor.ANSI.BLACK);
        verify(textGraphicsMock).fillRectangle(
                eq(new TerminalPosition(0, START_ROW)),
                eq(new TerminalSize(WIDTH, HEIGHT)),
                eq(' ')
        );

        verify(textGraphicsMock).setForegroundColor(TextColor.ANSI.WHITE);
        verify(textGraphicsMock).putString(1, START_ROW, "Health: 80");
    }

    @Test
    void testDrawWithQuestAndSword() {

        Quest questMock = mock(Quest.class);
        when(questMock.toString()).thenReturn("Kill 3 Zombies");

        when(infoBarMock.getHealth()).thenReturn(100);
        when(infoBarMock.getQuest()).thenReturn(questMock);
        when(infoBarMock.hasLongSword()).thenReturn(true);

        viewer.drawElements(guiMock);

        verify(textGraphicsMock).putString(1, START_ROW, "Health: 100");
        verify(textGraphicsMock).putString(1, START_ROW + 1, "Kill 3 Zombies");
        verify(textGraphicsMock).putString(1, START_ROW + 2, "Long Sword equipped: double range!");
    }

    @Test
    void testNoQuestNoSword() {
        when(infoBarMock.getHealth()).thenReturn(50);
        when(infoBarMock.getQuest()).thenReturn(null);
        when(infoBarMock.hasLongSword()).thenReturn(false);

        viewer.drawElements(guiMock);

        verify(textGraphicsMock, times(1)).putString(anyInt(), anyInt(), anyString());
        verify(textGraphicsMock).putString(1, START_ROW, "Health: 50");
    }
}