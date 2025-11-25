import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import java.io.IOException;

public class Game implements Runnable{
    private Screen screen;
    private Room room;
    private PlayerCharacter player;
    private KeyHandler keyHandler;
    private boolean running = true;

    public Game() {
        try {
            this.keyHandler = new KeyHandler();
            PlayerCharacter player = new PlayerCharacter(10, 10);
            this.player = new PlayerCharacter(10, 10);
            this.room = new Room(40, 20);
            TerminalSize terminalSize = new TerminalSize(40, 20);
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                    .setInitialTerminalSize(terminalSize);

            Terminal terminal = terminalFactory.createTerminal();
            this.screen = new TerminalScreen(terminal);

            screen.setCursorPosition(null);
            screen.startScreen();
            screen.doResizeIfNecessary();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void run() {
        int FPS = 60;
        long frameTime = 1000 / FPS;

        long lastMovementTime = 0;
        long movementCooldown = 100;

        while (running) {
            long startTime = System.currentTimeMillis();

            KeyStroke key = null;
            try {
                key = screen.pollInput();
            } catch (IOException e) {
                e.printStackTrace();
            }

            if (key != null) {
                long currentTime = System.currentTimeMillis();
                if (currentTime - lastMovementTime > movementCooldown) {
                    Command action = keyHandler.handleKey(key);
                    if (action != Command.NONE) {
                        update(action);
                        lastMovementTime = currentTime;
                    }
                }
            }

            draw();

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            if (sleepTime > 0) {
                try {
                    Thread.sleep(sleepTime);
                } catch (InterruptedException e) {
                }
            }
        }
        this.close();
    }

    private void update(Command action) {
        if(action == Command.CLOSE_GAME) {
            running = false;
            close();
        }

        player.update(action);
    }

    private void draw() {
        screen.clear();
        room.draw(screen.newTextGraphics());
        player.draw(screen.newTextGraphics());
        try {
            screen.refresh();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void close() {
        try {
            if (screen != null) {
                screen.stopScreen();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
