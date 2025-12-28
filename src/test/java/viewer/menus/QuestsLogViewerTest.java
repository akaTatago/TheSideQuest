package viewer.menus;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import game.GUI;
import model.menus.OptionButton;
import model.menus.QuestsLog;
import model.quests.HuntQuest;
import model.quests.QuestState;
import model.quests.Reward;
import model.world.elements.item.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class QuestsLogViewerTest {
    private QuestsLogViewer viewer;
    private QuestsLog mockLog;
    private GUI mockGui;
    private TextGraphics mockTg;

    @BeforeEach
    void setUp() {
        mockLog = mock(QuestsLog.class);
        mockGui = mock(GUI.class);
        Screen mockScreen = mock(Screen.class);
        mockTg = mock(TextGraphics.class);

        // 1. Configurar GUI e Dimensões
        when(mockGui.getScreen()).thenReturn(mockScreen);
        when(mockScreen.newTextGraphics()).thenReturn(mockTg);
        when(mockGui.getColumns()).thenReturn(80);
        when(mockGui.getRows()).thenReturn(24);

        // 2. Configurar Botões e Título
        when(mockLog.getTitle()).thenReturn(List.of("QUEST LOG"));
        OptionButton mockButton = mock(OptionButton.class);
        when(mockButton.getName()).thenReturn("EXIT");
        when(mockButton.getColor()).thenReturn(TextColor.ANSI.WHITE);
        when(mockButton.getSelectedColor()).thenReturn(TextColor.ANSI.YELLOW);

        when(mockLog.getOptions()).thenReturn(Arrays.asList(mockButton));
        when(mockLog.getSelectedButton()).thenReturn(mockButton);
        when(mockLog.getSelectedButtonIndex()).thenReturn(0);

        // 3. Configurar Quest (Utilizando o Enum real)
        HuntQuest mockQuest = mock(HuntQuest.class);
        when(mockLog.getAllQuests()).thenReturn(List.of(mockQuest));
        when(mockLog.getSelectedQuest()).thenReturn(mockQuest);

        when(mockQuest.getTitle()).thenReturn("Kill Orcs");
        when(mockQuest.getDescription()).thenReturn("Go to the forest.");

        // AQUI ESTÁ A MUDANÇA: Usamos o valor real do Enum
        when(mockQuest.getCurrentState()).thenReturn(QuestState.IN_PROGRESS);

        // 4. Configurar Recompensa (Para evitar NullPointer na cadeia)
        Reward mockReward = mock(Reward.class);
        Item mockItem = mock(Item.class);
        when(mockQuest.hasReward()).thenReturn(true);
        when(mockQuest.getReward()).thenReturn(mockReward);
        when(mockReward.getItem()).thenReturn(mockItem);
        when(mockItem.getName()).thenReturn("Magic Sword");

        viewer = new QuestsLogViewer(mockLog);
    }

    @Test
    void testDrawElements_Success() {
        viewer.drawElements(mockGui);

        // Verifica se o título da Quest e o Estado foram desenhados
        verify(mockTg, atLeastOnce()).putString(anyInt(), anyInt(), contains("Kill Orcs"));
        verify(mockTg, atLeastOnce()).putString(anyInt(), anyInt(), contains("STATUS: IN_PROGRESS"));
    }
}