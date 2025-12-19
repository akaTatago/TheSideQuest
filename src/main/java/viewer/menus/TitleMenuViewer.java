package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import model.menus.OptionButton;
import model.menus.TitleMenu;
import game.GUI;
import viewer.Viewer;

public class TitleMenuViewer extends Viewer<TitleMenu> {
    public TitleMenuViewer(TitleMenu titleMenu) {
        super(titleMenu);
    }

    @Override
    protected void drawElements(GUI gui) {
        var tg = gui.getScreen().newTextGraphics();

        TerminalSize size = gui.getScreen().getTerminalSize();
        int width = size.getColumns();
        int height = size.getRows();


        int startY = height / 4;
        tg.setForegroundColor(TextColor.ANSI.GREEN);
        tg.enableModifiers(SGR.BOLD);

        for (int i = 0; i < getModel().getTitle().size(); i++) {
            String line = getModel().getTitle().get(i);
            int x = (width - line.length()) / 2;
            tg.putString(x, startY + i, line);
        }
        tg.clearModifiers();

        int centerY = startY + getModel().getTitle().size() + 4;
        int sep = 0;

        for (OptionButton b : getModel().getOptions()) {
            String text = b.getName();
            int xPos = (width - text.length()) / 2;
            int yPos = centerY + sep;

            if (b == getModel().getSelectedButton()) {
                tg.setForegroundColor(TextColor.ANSI.RED);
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
