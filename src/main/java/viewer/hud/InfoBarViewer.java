package viewer.hud;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import game.GUI;
import model.InfoBar;
import model.quests.Quest;
import model.quests.QuestState;
import viewer.Viewer;

public class InfoBarViewer extends Viewer<InfoBar> {
    private final int startRow;
    private final int width;
    private final int height;

    public InfoBarViewer(InfoBar model, int startRow, int width, int height) {
        super(model);
        this.startRow = startRow;
        this.width = width;
        this.height = height;
    }

    @Override
    protected void drawElements(GUI gui) {
        TextGraphics tg = gui.getScreen().newTextGraphics();
        int spacer = 0;

        tg.setBackgroundColor(TextColor.ANSI.BLACK);
        tg.fillRectangle(new TerminalPosition(0, startRow), new TerminalSize(width, height), ' ');

        tg.setForegroundColor(TextColor.ANSI.WHITE);
        tg.putString(1, startRow + spacer, "Health: " + getModel().getHealth());
        spacer++;

        Quest quest = getModel().getQuest();
        if (quest != null) {
            tg.putString(1, startRow + spacer, quest.toString());
            spacer++;
        } else if (getModel().hadAReward()) {
            tg.setForegroundColor(TextColor.ANSI.GREEN);
            tg.putString(1, startRow + spacer, "You received a reward: ");
            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(1 + 23, startRow + spacer, getModel().getLastReward().toString());
            spacer++;
        }

        if (getModel().hasLongSword()) {
            tg.putString(1, startRow + spacer, "Long Sword equipped: double range!");
            spacer++;
        }
    }
}