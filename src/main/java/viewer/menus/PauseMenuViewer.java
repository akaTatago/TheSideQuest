package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import game.GUI;
import model.menus.OptionButton;
import model.menus.PauseMenu;
import viewer.Viewer;

public class PauseMenuViewer extends Viewer<PauseMenu> {
    public PauseMenuViewer(PauseMenu menu) {
        super(menu);
    }

    @Override
    protected void drawElements(GUI gui) {
        TextGraphics tg = gui.getScreen().newTextGraphics();
        TerminalSize size = gui.getScreen().getTerminalSize();
        int width = size.getColumns();
        int height = size.getRows();

        tg.setBackgroundColor(TextColor.ANSI.BLACK);
        tg.fillRectangle(new TerminalPosition(0, 0), size, ' ');

        String title = getModel().getTitle().get(0);
        tg.setForegroundColor(TextColor.ANSI.YELLOW);
        tg.enableModifiers(SGR.BOLD);
        tg.putString((width - title.length()) / 2, height / 3, title);
        tg.disableModifiers(SGR.BOLD);

        int centerY = height / 2;
        int sep = 0;
        for (OptionButton b : getModel().getOptions()) {
            String text = b.getName();
            int xPos = (width - text.length()) / 2;
            int yPos = centerY + sep;

            if (b == getModel().getSelectedButton()) {
                tg.setForegroundColor(b.getSelectedColor());
                tg.enableModifiers(SGR.BOLD);

                String decorated = "> " + text + " <";
                int xDecorated = (width - decorated.length()) / 2;

                tg.putString(xDecorated, yPos, decorated);
                tg.disableModifiers(SGR.BOLD);
            } else {
                tg.setForegroundColor(b.getColor());
                tg.putString(xPos, yPos, text);
            }
            sep += 2;
        }
    }
}