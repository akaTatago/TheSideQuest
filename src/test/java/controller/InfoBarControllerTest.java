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
    private InfoBar infoBarMock; // O modelo que vai ser atualizado

    @Mock
    private PlayerCharacter playerMock; // De onde vem a informação

    @Mock
    private Game gameMock; // Não é usado na lógica, mas é preciso para o método update

    @Mock
    private Quest questMock; // Mockamos a Quest para testar a descrição

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new InfoBarController(infoBarMock, playerMock);
    }

    @Test
    void testUpdateHealth() {
        // 1. Preparar o cenário: O player tem 85 de vida
        when(playerMock.getHealth()).thenReturn(85);

        // 2. Executar o update (O comando não interessa para este controller)
        controller.update(gameMock, Command.NONE);

        // 3. Verificar: O InfoBar recebeu o valor 85?
        verify(infoBarMock, times(1)).setHealth(85);
    }

    @Test
    void testUpdateWithActiveQuest() {
        // 1. Preparar o cenário: Configurar o TITLE (que é o que o controller pede)
        when(questMock.getTitle()).thenReturn("Kill the Dragon"); // <--- Mudado para getTitle
        when(playerMock.getActiveQuest()).thenReturn(questMock);

        // 2. Executar
        controller.update(gameMock, Command.NONE);

        // 3. Verificar: O InfoBar recebeu o título?
        verify(infoBarMock).setQuest("Kill the Dragon");
    }

    @Test
    void testUpdateWithNoActiveQuest() {
        // 1. Preparar o cenário: O player retorna null (sem quest)
        when(playerMock.getActiveQuest()).thenReturn(null);

        // 2. Executar
        controller.update(gameMock, Command.NONE);

        // 3. Verificar: O InfoBar deve receber "NO QUESTS"
        verify(infoBarMock).setQuest("NO QUESTS");
    }

    @Test
    void testUpdateBothHealthAndQuest() {
        // Teste combinado para garantir que faz tudo na mesma chamada
        when(playerMock.getHealth()).thenReturn(50);
        when(playerMock.getActiveQuest()).thenReturn(null);

        controller.update(gameMock, Command.UP);

        verify(infoBarMock).setHealth(50);
        verify(infoBarMock).setQuest("NO QUESTS");
    }
}