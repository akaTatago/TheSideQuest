package controller;

import game.Game;
import model.InfoBar;
import model.enums.Command;
import model.quests.Quest;
import model.world.elements.item.Item;
import model.Inventory;
import model.world.elements.player.PlayerCharacter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class InfoBarControllerTest {
    private InfoBar infoBarMock;
    private PlayerCharacter playerMock;
    private Inventory inventoryMock;
    private InfoBarController controller;
    private Game gameMock;

    @BeforeEach
    void setUp() {
        infoBarMock = mock(InfoBar.class);
        playerMock = mock(PlayerCharacter.class);
        inventoryMock = mock(Inventory.class);
        gameMock = mock(Game.class);

        when(playerMock.getInventory()).thenReturn(inventoryMock);

        controller = new InfoBarController(infoBarMock, playerMock);
    }

    @Test
    void testUpdateSyncsHealthAndQuest() {

        Quest questMock = mock(Quest.class);


        when(playerMock.getHealth()).thenReturn(90);
        when(playerMock.getActiveQuest()).thenReturn(questMock);
        when(inventoryMock.hasItem(any(Item.class))).thenReturn(false);

        controller.update(gameMock, Command.NONE);


        verify(infoBarMock).setHealth(90);
        verify(infoBarMock).setQuest(questMock);
    }

    @Test
    void testUpdateClearsQuestWhenNull() {
        when(playerMock.getHealth()).thenReturn(100);
        when(playerMock.getActiveQuest()).thenReturn(null);

        controller.update(gameMock, Command.NONE);

        verify(infoBarMock).clearQuest();
        verify(infoBarMock, never()).setQuest(any());
    }

    @Test
    void testUpdateDetectsLongSword() {

        when(inventoryMock.hasItem(argThat(item -> item.getName().equals("long sword")))).thenReturn(true);

        controller.update(gameMock, Command.NONE);

        verify(infoBarMock).setHasLongSword(true);
    }

    @Test
    void testUpdateNoLongSword() {
        when(inventoryMock.hasItem(any(Item.class))).thenReturn(false);

        controller.update(gameMock, Command.NONE);

        verify(infoBarMock).setHasLongSword(false);
    }
}