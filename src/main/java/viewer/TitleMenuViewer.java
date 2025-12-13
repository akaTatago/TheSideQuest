package viewer;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.screen.Screen;
import model.OptionButton;
import model.TitleMenu;
import model.GUI;

import java.io.IOException;

public class TitleMenuViewer extends Viewer<TitleMenu>{
    public TitleMenuViewer(TitleMenu titleMenu) {
        super(titleMenu);
    }

    @Override
    protected void drawElements(GUI gui) {
        var tg = gui.getScreen().newTextGraphics();

        TerminalSize size = gui.getScreen().getTerminalSize();
        int width = size.getColumns();
        int height = size.getRows();

        String[] titleArt = {
                " ____   _   _   _____           _____   _____   ____    _____   _____   _   _   _____   _____   _____  ",
                "|_   _| | | | | |  ___|         /  ___| |_   _| |  _ \\  |  ___| |  _  | | | | | |  ___| /  ___| |_   _| ",
                "  | |   | |_| | | |__           \\ `--.    | |   | | \\ \\ | |__   | | | | | | | | | |__   \\ `--.    | |   ",
                "  | |   |  _  | |  __|           `--. \\   | |   | | | | |  __|  | | | | | | | | |  __|   `--. \\   | |   ",
                "  | |   | | | | | |___          /\\__/ /  _| |_  | |_/ / | |___  \\ \\/_/  | |_| | | |___  /\\__/ /   | |   ",
                "  \\_/   \\_| |_/ \\____/          \\____/  |_____| |____/  \\____/   \\___/   \\___/  \\____/  \\____/    \\_/   "
        };

        int startY = height / 2 - titleArt.length - 1;
        for (int i = 0; i < titleArt.length; i++) {
            String line = titleArt[i];
            int x = (width - line.length()) / 2;
            tg.setForegroundColor(TextColor.ANSI.GREEN);
            tg.putString(x, startY + i, line);
        }

        int centerY = height / 2;
        int startX = (width - getModel().getOptions().get(0).getName().length()) / 2;

        int sep = 0;
        for (OptionButton b : getModel().getOptions()) {
            int xPos = (width - b.getName().length()) / 2;

            if (b == getModel().getSelectedButton()) {
                tg.setForegroundColor(TextColor.ANSI.RED);
                tg.enableModifiers(SGR.BOLD);

                String decorated = ">" + b.getName() + "<";
                int xDecorated = (width - decorated.length()) / 2;

                tg.putString(xDecorated, centerY + sep, decorated);

                tg.disableModifiers(SGR.BOLD);
            }
            else {
                tg.setForegroundColor(b.getColor());
                tg.putString(xPos, centerY + sep, b.getName());
            }
            sep += 2;
        }

    }
}
