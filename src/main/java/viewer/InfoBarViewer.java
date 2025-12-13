package viewer;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.InfoBar;

public class InfoBarViewer {
    private int startRow;
    private int width;
    private int height;

    public InfoBarViewer(int startRow, int width, int height) {
        this.startRow = startRow;
        this.width = width;
        this.height = height;
    }

    public void draw(InfoBar infoBar, Screen screen) {
        TextGraphics tg = screen.newTextGraphics();

        // Limpa a área da HUD
        tg.setBackgroundColor(TextColor.ANSI.BLACK);
        tg.fillRectangle(new TerminalPosition(0, startRow), new TerminalSize(width, height), ' ');

        // Desenha os dados da HUD
        tg.setForegroundColor(TextColor.ANSI.WHITE);
        tg.putString(1, startRow, "Health: " + infoBar.getHealth() + " | Quest: " + infoBar.getQuest());
    }
}
