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

        when(activeQuestMock.getTitle()).thenReturn("Kill the dragon");
        when(completedQuestMock1.getTitle()).thenReturn("Collect some flowers");
        when(completedQuestMock2.getTitle()).thenReturn("Speak with the king");
    }

    @Test
    void testInitializationWithQuests() {

        List<Quest> completed = Arrays.asList(completedQuestMock1, completedQuestMock2);


        QuestsLog log = new QuestsLog(activeQuestMock, completed);


        assertEquals(3, log.getAllQuests().size());
        assertTrue(log.getAllQuests().contains(activeQuestMock));
        assertTrue(log.getAllQuests().contains(completedQuestMock1));


        assertEquals(4, log.getOptions().size());


        assertEquals("Kill the dragon", log.getOptions().get(0).getName());
        assertEquals("Collect some flowers", log.getOptions().get(1).getName());
        assertEquals("EXIT", log.getOptions().get(3).getName());
    }

    @Test
    void testInitializationWithNulls() {

        QuestsLog log = new QuestsLog(null, null);


        assertTrue(log.getAllQuests().isEmpty());
        assertEquals(1, log.getOptions().size());
        assertEquals("EXIT", log.getOptions().get(0).getName());
    }

    @Test
    void testGetSelectedQuest() {
        List<Quest> completed = List.of(completedQuestMock1);
        QuestsLog log = new QuestsLog(activeQuestMock, completed);


        assertEquals(activeQuestMock, log.getSelectedQuest());


        log.setSelectedButton(1);
        assertEquals(completedQuestMock1, log.getSelectedQuest());
    }

    @Test
    void testGetSelectedQuestWhenExitIsSelected() {

        QuestsLog log = new QuestsLog(activeQuestMock, new ArrayList<>());


        log.setSelectedButton(1);


        assertNull(log.getSelectedQuest());
        assertEquals("EXIT", log.getSelectedButton().getName());
    }

    @Test
    void testIsExitSelected() {
        QuestsLog log = new QuestsLog(activeQuestMock, null);


        log.setSelectedButton(0);
        assertFalse(log.isExitSelected());

        log.setSelectedButton(1);
        assertTrue(log.isExitSelected());
    }

    @Test
    void testButtonColors() {
        QuestsLog log = new QuestsLog(activeQuestMock, null);


        OptionButton questBtn = log.getOptions().get(0);
        assertEquals(TextColor.ANSI.WHITE, questBtn.getColor());
        assertEquals(TextColor.ANSI.YELLOW, questBtn.getSelectedColor());


        OptionButton exitBtn = log.getOptions().get(1);
        assertEquals(TextColor.ANSI.GREEN, exitBtn.getColor());
        assertEquals(TextColor.ANSI.RED, exitBtn.getSelectedColor());
    }

    @Test
    void testCompletedQuestIsNotAddedToOptions() {
        // make sure the last completed quest does not appear twice +/-
        Quest completedQuest = mock(Quest.class);
        when(completedQuest.toString()).thenReturn("The quest has been completed");

        QuestsLog log = new QuestsLog(completedQuest, null);

        assertEquals(1, log.getOptions().size());
        assertEquals("EXIT", log.getOptions().getFirst().getName());
    }

}