package model.menus;

import com.googlecode.lanterna.TextColor;
import model.quests.Quest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class QuestsLogTest {

    @Mock
    private Quest activeQuestMock;

    @Mock
    private Quest completedQuestMock1;

    @Mock
    private Quest completedQuestMock2;

    @BeforeEach
    void setUp() {
        // Configuramos os mocks para devolverem títulos,
        // pois o construtor do QuestsLog chama q.getTitle()
        when(activeQuestMock.getTitle()).thenReturn("Matar Dragão");
        when(completedQuestMock1.getTitle()).thenReturn("Apanhar Flores");
        when(completedQuestMock2.getTitle()).thenReturn("Falar com o Rei");
    }

    @Test
    void testInitializationWithQuests() {
        // Arrange
        List<Quest> completed = Arrays.asList(completedQuestMock1, completedQuestMock2);

        // Act
        QuestsLog log = new QuestsLog(activeQuestMock, completed);

        // Assert - Lista interna de Quests
        assertEquals(3, log.getAllQuests().size()); // 1 ativa + 2 completas
        assertTrue(log.getAllQuests().contains(activeQuestMock));
        assertTrue(log.getAllQuests().contains(completedQuestMock1));

        // Assert - Botões (Quests + 1 botão de EXIT)
        assertEquals(4, log.getOptions().size());

        // Verifica titulos dos botões
        assertEquals("Matar Dragão", log.getOptions().get(0).getName());
        assertEquals("Apanhar Flores", log.getOptions().get(1).getName());
        assertEquals("EXIT", log.getOptions().get(3).getName());
    }

    @Test
    void testInitializationWithNulls() {
        // Testar robustez: e se não houver quest ativa nem completas?
        QuestsLog log = new QuestsLog(null, null);

        // Assert
        assertTrue(log.getAllQuests().isEmpty());
        assertEquals(1, log.getOptions().size()); // Só o botão EXIT
        assertEquals("EXIT", log.getOptions().get(0).getName());
    }

    @Test
    void testGetSelectedQuest() {
        List<Quest> completed = List.of(completedQuestMock1);
        QuestsLog log = new QuestsLog(activeQuestMock, completed);

        // Estado inicial: índice 0 (Active Quest)
        assertEquals(activeQuestMock, log.getSelectedQuest());

        // Mudar para índice 1 (Completed Quest)
        log.setSelectedButton(1);
        assertEquals(completedQuestMock1, log.getSelectedQuest());
    }

    @Test
    void testGetSelectedQuestWhenExitIsSelected() {
        // Arrange: 1 Ativa, 0 Completas -> Botões: [0:Quest, 1:EXIT]
        QuestsLog log = new QuestsLog(activeQuestMock, new ArrayList<>());

        // Selecionar o botão EXIT (índice 1)
        log.setSelectedButton(1);

        // Assert: Deve retornar null porque o botão EXIT não corresponde a uma Quest
        assertNull(log.getSelectedQuest());
        assertEquals("EXIT", log.getSelectedButton().getName());
    }

    @Test
    void testIsExitSelected() {
        QuestsLog log = new QuestsLog(activeQuestMock, null);
        // Botões: [0: Quest, 1: EXIT]

        // 1. Seleciona Quest
        log.setSelectedButton(0);
        assertFalse(log.isExitSelected());

        // 2. Seleciona Exit
        log.setSelectedButton(1);
        assertTrue(log.isExitSelected());
    }

    @Test
    void testButtonColors() {
        QuestsLog log = new QuestsLog(activeQuestMock, null);

        // Botão da Quest (Branco/Amarelo)
        OptionButton questBtn = log.getOptions().get(0);
        assertEquals(TextColor.ANSI.WHITE, questBtn.getColor());
        assertEquals(TextColor.ANSI.YELLOW, questBtn.getSelectedColor());

        // Botão de Exit (Verde/Vermelho - deve ser o índice 1)
        OptionButton exitBtn = log.getOptions().get(1);
        assertEquals(TextColor.ANSI.GREEN, exitBtn.getColor());
        assertEquals(TextColor.ANSI.RED, exitBtn.getSelectedColor());
    }
}