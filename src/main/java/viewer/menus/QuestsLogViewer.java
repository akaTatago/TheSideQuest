package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.GUI;
import model.OptionButton;
import model.menus.QuestsLog;
import model.quests.Quest;
import viewer.Viewer;

public class QuestsLogViewer extends Viewer<QuestsLog>{
    public QuestsLogViewer(QuestsLog menu) {
        super(menu);
    }

    protected void drawElements(GUI gui) {
        TextGraphics tg = gui.getScreen().newTextGraphics();
        int width = gui.getColumns();
        int height = gui.getRows();
        int midX = width / 3;

        tg.setBackgroundColor(TextColor.ANSI.BLACK);
        tg.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(width, height), ' ');
        tg.setForegroundColor(TextColor.ANSI.WHITE);
        for (int i = 2; i < height - 2; i++) tg.putString(midX, i, "|");

        tg.enableModifiers(SGR.BOLD);
        tg.putString(2, 1, getModel().getTitle().get(0));
        tg.disableModifiers(SGR.BOLD);

        int y = 4;
        for (int i = 0; i < getModel().getAllQuests().size(); i++) {
            Quest q = getModel().getAllQuests().get(i);
            if (i == getModel().getSelectedButtonIndex()) {
                tg.setForegroundColor(getModel().getSelectedButton().getSelectedColor());
                tg.enableModifiers(SGR.BOLD);
                tg.putString(2, y, "> " + q.getTitle());
                tg.disableModifiers(SGR.BOLD);
            } else {
                tg.setForegroundColor(getModel().getSelectedButton().getColor());
                tg.putString(4, y, q.getTitle());
            }
            y += 2;
        }

        int exitY = height - 4;
        OptionButton exit = getModel().getOptions().getLast();
        String exitText = exit.getName();
        int exitX = (width - exitText.length()) / 2;

        if (getModel().isExitSelected()) {
            tg.setForegroundColor(exit.getSelectedColor());
            tg.enableModifiers(SGR.BOLD);
            tg.putString(exitX - 2, exitY, "> " + exitText + " <");
            tg.disableModifiers(SGR.BOLD);
        } else {
            tg.setForegroundColor(exit.getColor());
            tg.putString(exitX, exitY, exitText);
        }

        // 4. Lado Direito: Detalhes
        Quest selected = getModel().getSelectedQuest();
        if (selected != null) {
            int rightX = midX + 4;
            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(rightX, 4, "TITLE: " + selected.getTitle());

            tg.putString(rightX, 6, "STATUS: " + selected.getCurrentState().toString());
            tg.putString(rightX, 8, "DESCRIPTION:");
            tg.putString(rightX, 10, selected.getDescription());

            if (selected.hasReward()) {
                tg.putString(rightX, 14, "REWARD: " + selected.getReward().getItem().getName());
            }
        }
    }
}
