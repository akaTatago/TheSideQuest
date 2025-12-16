package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import model.GUI;
import model.menus.saves.NewSave;
import viewer.Viewer;

public class NewSaveViewer extends Viewer<NewSave> {

    public NewSaveViewer(NewSave model) {
        super(model);
    }

    @Override
    protected void drawElements(GUI gui) {
        var tg = gui.getScreen().newTextGraphics();
        TerminalSize size = gui.getScreen().getTerminalSize();

        int width = size.getColumns();
        int height = size.getRows();

        String title = "CREATE NEW SAVE";
        String input = getModel().getName() + "_";

        tg.setForegroundColor(TextColor.ANSI.YELLOW);
        tg.enableModifiers(SGR.BOLD);
        tg.putString((width - title.length()) / 2, height / 3, title);
        tg.disableModifiers(SGR.BOLD);

        tg.setForegroundColor(TextColor.ANSI.WHITE);
        tg.putString((width - input.length()) / 2, height / 2, input);

        tg.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
        tg.putString(
                (width - 30) / 2,
                height / 2 + 2,
                "ENTER = confirm | ESC = cancel"
        );
        tg.putString(
                (width - 46) / 2,
                height / 2 + 4,
                "(Only letters, numbers, dashed and underlines)"
        );
    }
}
