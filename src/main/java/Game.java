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
            this.room = new Room(120, 32);
            TerminalSize terminalSize = new TerminalSize(120, 40);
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

    private Command handleKey(KeyStroke key) throws IOException {
        if(key.getKeyType() == KeyType.Escape || key.getKeyType() == KeyType.EOF) {
            this.running = false;
            return Command.NONE;
        }
        else {
            return keyHandler.handleKey(key, screen);
        }
    }

    public void run() {
        try {
            screen.doResizeIfNecessary(); // opcional, garante que o terminal está atualizado
            MenuScreen menu = new MenuScreen();
            MenuScreen.Option opt = menu.show(screen);

            if (opt == MenuScreen.Option.EXIT) {
                running = false;
                close();
                return;
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // continua com o loop do jogo
        int FPS = 60;
        long frameTime = 1000 / FPS;

        long lastMovementTime = 0;
        long movementCooldown = 10;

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
                    Command action = null;
                    try {
                        action = handleKey(key);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    if (action != null) {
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
                } catch (InterruptedException e) {}
            }
        }
        this.close();
    }



    private void update(Command action) {
        player.update(action,room);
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
