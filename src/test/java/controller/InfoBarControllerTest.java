package controller;

import game.Game;
import model.InfoBar;
import model.world.elements.player.PlayerCharacter;
import model.enums.Command;
import model.quests.Quest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

class InfoBarControllerTest {

    private InfoBarController controller;

    @Mock
    private InfoBar infoBarMock;

    @Mock
    private PlayerCharacter playerMock;

    @Mock
    private Game gameMock;

    @Mock
    private Quest questMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new InfoBarController(infoBarMock, playerMock);
    }

    @Test
    void testUpdateHealth() {

        when(playerMock.getHealth()).thenReturn(85);

        controller.update(gameMock, Command.NONE);

        verify(infoBarMock, times(1)).setHealth(85);
    }

    @Test
    void testUpdateWithActiveQuest() {
        when(questMock.getTitle()).thenReturn("Kill the Dragon");

        controller.update(gameMock, Command.NONE);

        verify(infoBarMock).setQuest("Kill the Dragon");
    }

    @Test
    void testUpdateWithNoActiveQuest() {
        when(playerMock.getActiveQuest()).thenReturn(null);

        controller.update(gameMock, Command.NONE);

        verify(infoBarMock).setQuest("NO QUESTS");
    }

    @Test
    void testUpdateBothHealthAndQuest() {

        when(playerMock.getHealth()).thenReturn(50);
        when(playerMock.getActiveQuest()).thenReturn(null);

        controller.update(gameMock, Command.UP);

        verify(infoBarMock).setHealth(50);
        verify(infoBarMock).setQuest("NO QUESTS");
    }
}