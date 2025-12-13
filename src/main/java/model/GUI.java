package model;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import model.enums.Command;

import java.io.IOException;

public class GUI {
    private Screen screen;
    int width;
    int height;

    public GUI() {
        this.width = 120;
        this.height = 40;
        TerminalSize terminalSize = new TerminalSize(this.width, this.height);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize);

        Terminal terminal = null;
        try {
            terminal = terminalFactory.createTerminal();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            this.screen = new TerminalScreen(terminal);

            this.screen.setCursorPosition(null);
            this.screen.startScreen();
            this.screen.doResizeIfNecessary();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Constructor for tests and tests only!
    public GUI(Screen screen) {
        this.screen = screen;
    }

    public KeyStroke getNextAction() throws IOException {
        KeyStroke key = screen.pollInput();
        return key;
    }

    /*public Command getNextCommand() throws IOException {
        KeyStroke key = screen.pollInput();
        if (key == null) return Command.NONE;

        if (key.getKeyType() == KeyType.ArrowUp) return Command.UP;
        if (key.getKeyType() == KeyType.ArrowDown) return Command.DOWN;
        if (key.getKeyType() == KeyType.ArrowLeft) return Command.LEFT;
        if (key.getKeyType() == KeyType.ArrowRight) return Command.RIGHT;
        if (key.getKeyType() == KeyType.Enter) return Command.SELECT;
        if (key.getKeyType() == KeyType.EOF) return Command.CLOSE_GAME;

        if (key.getKeyType() == KeyType.Character && key.getCharacter() != null) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'w') return Command.UP;
            if (c == 's') return Command.DOWN;
            if (c == 'a') return Command.LEFT;
            if (c == 'd') return Command.RIGHT;
            if (c == 'z') return Command.SELECT;

            if (c == 'q') {
                return Command.CLOSE_GAME;
            }
        }
        return Command.NONE;
    }*/

    public void clear(){
        screen.clear();
    }

    public void refresh() throws IOException {
        screen.refresh();
    }

    public void close() throws IOException {
        screen.close();
    }

    public Screen getScreen() {
        return screen;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
