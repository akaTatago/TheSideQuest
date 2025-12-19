package viewer.menus;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import game.GUI;
import model.menus.OptionButton;
import model.menus.SeeingInventory;
import viewer.Viewer;

public class SeeingInventoryViewer extends Viewer<SeeingInventory> {
    public SeeingInventoryViewer(SeeingInventory menu) {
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

        int nameColumnWidth = 28;     // item name length
        int amountColumnWidth = 4;  // item amount length
        int totalWidth = nameColumnWidth + amountColumnWidth + 1;

        int x = (width - totalWidth) / 2;
        int y = height / 2 - getModel().getOptions().size() / 2;

        for (OptionButton b : getModel().getOptions()) {
            String text = b.getName();

            String name = text;
            String quantity = ""; // if text is not from an Inventory Entry, this will be ""

            if (text.contains("->")) {
                String[] parts = text.split("->");
                name = parts[0].trim();
                quantity = parts[1].trim();
            }

            String line = String.format(
                    "%-" + nameColumnWidth   + "s %"
                         + amountColumnWidth + "s",
                    name,
                    quantity
            );

            if (b == getModel().getSelectedButton()) {
                tg.setForegroundColor(b.getSelectedColor());
                tg.enableModifiers(SGR.BOLD);

                if (quantity.isEmpty()) {
                    if (!text.contains("Nothing")) text = "> " + text + " <";
                    tg.putString((width - text.length()) / 2, y, text);
                } else {
                    tg.putString(x, y, line);
                }

                tg.disableModifiers(SGR.BOLD);
            } else {
                tg.setForegroundColor(b.getColor());

                if (quantity.isEmpty()) {
                    tg.putString((width - text.length()) / 2, y, text);
                } else {
                    tg.putString(x, y, line);
                }
            }
            y += 2;
        }
    }
}