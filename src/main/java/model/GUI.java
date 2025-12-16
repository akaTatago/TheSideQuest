package model;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFontConfiguration;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

public class GUI {
    private Screen screen;
    private int columns;
    private int rows;

    public GUI() {
        this.columns = 120;   // default columns / "width"
        this.rows = 48;       // default rows / "height"
        try {
            // adapt the font size so that the window always uses targetHeight
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            int screenHeight = screenSize.height;
            int targetHeight = (int)(screenHeight * 0.8); // height of 80% of the PC's screen
            int fontSize = targetHeight / this.rows;

            Font font = new Font("Monospaced", Font.PLAIN, fontSize);

            // Code to add a custom font:
            // InputStream fontStream = getClass().getResourceAsStream("/fonts/font_name.ttf");
            // Font baseFont = Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(fontStream));
            // Font gameFont = baseFont.deriveFont(Font.PLAIN, fontSize);

            Terminal terminal = new DefaultTerminalFactory()
                    .setInitialTerminalSize(new TerminalSize(columns, rows))
                    .setTerminalEmulatorFontConfiguration(
                            SwingTerminalFontConfiguration.newInstance(font)
                    )
                    .createTerminal();

            this.screen = new TerminalScreen(terminal);
            this.screen.startScreen();
            this.screen.setCursorPosition(null);
        } catch (IOException e) {
            e.printStackTrace();
        }// catch (FontFormatException e) {
           // throw new RuntimeException(e);
        //}
    }

    public Screen getScreen() {
        return screen;
    }

    public void clear() {
        screen.clear();
    }

    public void refresh() throws IOException {
        screen.refresh();
    }

    public int getWidth() {
        return columns;
    }

    public int getHeight() {
        return rows;
    }

    public void close() throws IOException {
        screen.close();
    }

    public KeyStroke getNextAction() throws IOException {
        return screen.pollInput();
    }
}
