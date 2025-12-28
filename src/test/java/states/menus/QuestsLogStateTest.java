package states.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import controller.menus.QuestsLogController;
import model.enums.Command;
import model.menus.QuestsLog;
import model.quests.Quest;
import model.world.World;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class QuestsLogStateTest {

    private QuestsLogState questsLogState;
    private World mockWorld;
    private Quest mockActiveQuest;
    private List<Quest> mockCompletedQuests;

    @BeforeEach
    void setUp() {
        mockWorld = mock(World.class);
        mockActiveQuest = mock(Quest.class);

        // Configuramos o mock para o título da quest, pois o construtor do QuestsLog usa q.getTitle()
        when(mockActiveQuest.getTitle()).thenReturn("Quest Ativa");

        Quest completed1 = mock(Quest.class);
        when(completed1.getTitle()).thenReturn("Quest Concluída");
        mockCompletedQuests = Arrays.asList(completed1);

        questsLogState = new QuestsLogState(mockWorld, mockActiveQuest, mockCompletedQuests);
    }

    @Test
    void testInitializationWithQuests() {
        QuestsLog model = questsLogState.getModel();

        Assertions.assertNotNull(model);
        // Verifica se a lista allQuests contém as duas missões (ativa + concluída)
        Assertions.assertEquals(2, model.getAllQuests().size());

        // Verifica se os botões foram criados (2 quests + 1 botão EXIT)
        Assertions.assertEquals(3, model.getOptions().size());
    }

    @Test
    void testGetSelectedQuest() {
        QuestsLog model = questsLogState.getModel();

        // Por padrão, o índice selecionado é 0 (a primeira quest)
        Assertions.assertEquals(mockActiveQuest, model.getSelectedQuest());
    }

    @Test
    void testIsExitSelected() {
        QuestsLog model = questsLogState.getModel();

        // Simula a seleção do último botão (EXIT)
        model.setSelectedButton(2);
        Assertions.assertTrue(model.isExitSelected());
    }

    @Test
    void testGetCommand_BasicNavigation() {
        Assertions.assertEquals(Command.UP, questsLogState.getCommand(new KeyStroke(KeyType.ArrowUp)));
        Assertions.assertEquals(Command.SELECT, questsLogState.getCommand(new KeyStroke(KeyType.Enter)));
    }
}