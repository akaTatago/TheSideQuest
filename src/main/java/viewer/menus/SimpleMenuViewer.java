package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import game.GUI;
import model.menus.OptionButton;
import model.menus.Menu;
import viewer.Viewer;

public class SimpleMenuViewer<T extends Menu> extends Viewer<T> {
    public SimpleMenuViewer(T menu) {
        super(menu);
    }

    @Override
    protected void drawElements(GUI gui) {
        var tg = gui.getScreen().newTextGraphics();
        TerminalSize size = gui.getScreen().getTerminalSize();

        int width = size.getColumns();
        int height = size.getRows();

        int startY = height / 4;
        tg.setForegroundColor(TextColor.ANSI.YELLOW);
        tg.enableModifiers(SGR.BOLD);
        int x = (width - getModel().getTitle().getFirst().length()) / 2;
        tg.putString(x, startY, getModel().getTitle().getFirst());
        tg.disableModifiers(SGR.BOLD);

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
                if (b.isSelectable())
                    tg.setForegroundColor(b.getColor());
                else
                    tg.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT); // gray-ish
                tg.putString(xPos, yPos, text);
            }
            sep += 2;
        }

    }
}
