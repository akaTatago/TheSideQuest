import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.TerminalSize;
import java.io.IOException;import com.googlecode.lanterna.TextColor;

public class MenuScreen {

    public enum Option {
        START,
        EXIT
    }

    private Option selected = Option.START;

    public Option show(Screen screen) throws IOException {
        boolean menuRunning = true;

        // força desenho inicial
        boolean needsRedraw = true;

        // armazena o tamanho anterior para detectar redimensionamento
        TerminalSize lastSize = screen.getTerminalSize();

        while (menuRunning) {
            // detecta resize
            TerminalSize currentSize = screen.doResizeIfNecessary();
            if (currentSize != null && !currentSize.equals(lastSize)) {
                lastSize = currentSize;
                needsRedraw = true;
            }

            // input não-bloqueante
            KeyStroke key = screen.pollInput();
            if (key != null) {
                switch (key.getKeyType()) {
                    case ArrowUp:
                        if (selected != Option.START) {
                            selected = Option.START;
                            needsRedraw = true;
                        }
                        break;
                    case ArrowDown:
                        if (selected != Option.EXIT) {
                            selected = Option.EXIT;
                            needsRedraw = true;
                        }
                        break;
                    case Enter:
                        return selected;
                    case Escape:
                        return Option.EXIT;
                }
            }

            // redesenha apenas se necessário
            if (needsRedraw) {
                drawMenu(screen);
                needsRedraw = false;
            }

            // pequena pausa para não sobrecarregar CPU
            try {
                Thread.sleep(20); // ~50 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        return Option.EXIT;
    }

    private void drawMenu(Screen screen) throws IOException {
        screen.clear();
        var tg = screen.newTextGraphics();

        TerminalSize size = screen.getTerminalSize();
        int width = size.getColumns();
        int height = size.getRows();

        // ASCII art do título
        String[] titleArt = {
                " ____   _   _   _____           _____   _____   ____    _____   _____   _   _   _____   _____   _____  ",
                "|_   _| | | | | |  ___|         /  ___| |_   _| |  _ \\  |  ___| |  _  | | | | | |  ___| /  ___| |_   _| ",
                "  | |   | |_| | | |__           \\ `--.    | |   | | \\ \\ | |__   | | | | | | | | | |__   \\ `--.    | |   ",
                "  | |   |  _  | |  __|           `--. \\   | |   | | | | |  __|  | | | | | | | | |  __|   `--. \\   | |   ",
                "  | |   | | | | | |___          /\\__/ /  _| |_  | |_/ / | |___  \\ \\/_/  | |_| | | |___  /\\__/ /   | |   ",
                "  \\_/   \\_| |_/ \\____/          \\____/  |_____| |____/  \\____/   \\___/   \\___/  \\____/  \\____/    \\_/   "
        };

        // calcula posição vertical centralizada
        int startY = height / 2 - titleArt.length - 1;
        for (int i = 0; i < titleArt.length; i++) {
            String line = titleArt[i];
            int x = (width - line.length()) / 2; // centraliza horizontalmente
            tg.setForegroundColor(TextColor.ANSI.GREEN); // título verde
            tg.putString(x, startY + i, line);
        }

        // opções do menu
        String startOption = "  Start  ";
        String exitOption  = "  Exit  ";

        int centerY = height / 2;
        int startX = (width - startOption.length()) / 2;
        int exitX  = (width - exitOption.length()) / 2;

        // Start
        if (selected == Option.START) {
            tg.setForegroundColor(TextColor.ANSI.RED);
            tg.putString(startX, centerY, "> START <");
        } else {
            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(startX, centerY, startOption);
        }

        // Exit
        if (selected == Option.EXIT) {
            tg.setForegroundColor(TextColor.ANSI.RED);
            tg.putString(exitX, centerY + 2, "> EXIT <");
        } else {
            tg.setForegroundColor(TextColor.ANSI.WHITE);
            tg.putString(exitX, centerY + 2, exitOption);
        }

        screen.refresh();
    }
}