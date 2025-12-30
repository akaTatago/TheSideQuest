package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import game.GUI;
import model.menus.OptionButton;
import model.menus.QuestsLog;
import model.quests.FindQuest;
import model.quests.HuntQuest;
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

        for (OptionButton b : getModel().getOptions()) {
            if (b.getName().contains("EXIT")) continue;
            if (b == getModel().getSelectedButton()) {
                tg.setForegroundColor(getModel().getSelectedButton().getSelectedColor());
                tg.enableModifiers(SGR.BOLD);
                tg.putString(2, y, "> " + b.getName());
                tg.disableModifiers(SGR.BOLD);
            } else {
                tg.setForegroundColor(getModel().getSelectedButton().getColor());
                tg.putString(4, y, b.getName());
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

        Quest selected = getModel().getSelectedQuest();
        if (selected != null && !getModel().isExitSelected()) {
            int rightX = midX + 4;
            int Y = 4, sep = 2;
            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(rightX, Y, "TITLE: " + selected.getTitle());
            Y += sep;

            tg.putString(rightX, Y, "NPC's name: " + selected.getOwnerName());
            Y += sep;

            tg.putString(rightX, Y, "STATUS: ");
            if (selected.getCurrentState().toString().equals("CLAIM_REWARD"))
                tg.setForegroundColor(TextColor.ANSI.GREEN);
            tg.putString(rightX + 8, Y, selected.getCurrentState().toString());
            tg.setForegroundColor(TextColor.ANSI.WHITE);
            Y += sep;

            tg.putString(rightX, Y, "DESCRIPTION:");
            Y += 1;
            tg.putString(rightX, Y, selected.getDescription());
            Y += sep + 1;

            if (selected.hasReward()) {
                tg.putString(rightX, 14, "REWARD: " + selected.getReward().getItem().getName());
                Y += sep;
            }

            if (selected instanceof HuntQuest huntQuest && huntQuest.getAmountLeft() > 0) {
                tg.putString(rightX, 16, "ENEMY: " + huntQuest.objective());
                Y += sep;
            }else if (selected instanceof FindQuest findQuest && findQuest.getAmountLeft() > 0){
                tg.putString(rightX, 16, "FIND: " + findQuest.objective());
                Y += sep;
            }
        }
    }
}
