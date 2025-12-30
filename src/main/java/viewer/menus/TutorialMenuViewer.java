package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import game.GUI;
import model.menus.OptionButton;
import model.menus.TutorialMenu;
import viewer.Viewer;

public class TutorialMenuViewer extends Viewer<TutorialMenu> {

    public TutorialMenuViewer(TutorialMenu model) {
        super(model);
    }

    @Override
    public void drawElements(GUI gui) {
        TextGraphics tg = gui.getScreen().newTextGraphics();
        TerminalSize size = gui.getScreen().getTerminalSize();
        int width = size.getColumns();
        int height = size.getRows();

        // 1. Title
        int startY = height / 6;
        tg.setForegroundColor(TextColor.ANSI.CYAN);
        for (int i = 0; i < getModel().getTitle().size(); i++) {
            String line = getModel().getTitle().get(i);
            int x = (width - line.length()) / 2;
            tg.putString(x, startY + i, line);
        }

        // 2. Instructions
        int textStartY = startY + getModel().getTitle().size() + 2;

        for (int i = 0; i < getModel().getInstructions().size(); i++) {
            String line = getModel().getInstructions().get(i);

            if (line.contains("How to Play")) {
                tg.setForegroundColor(TextColor.ANSI.GREEN);
                tg.enableModifiers(SGR.BOLD);
            } else {
                tg.setForegroundColor(TextColor.ANSI.WHITE); // main color -> white
                tg.disableModifiers(SGR.BOLD);
            }

            int x = (width - line.length()) / 2;
            tg.putString(x, textStartY + i, line);
        }

        // 3. EXIT Button
        int buttonY = height - 4;
        OptionButton exitButton = getModel().getOptions().get(0);

        tg.setForegroundColor(TextColor.ANSI.RED);
        tg.enableModifiers(SGR.BOLD);
        String decorated = "> " + exitButton.getName() + " <";
        int xDecorated = (width - decorated.length()) / 2;
        tg.putString(xDecorated, buttonY, decorated);
        tg.disableModifiers(SGR.BOLD);
    }
}