import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.TerminalSize;

import java.io.IOException;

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

        // textos do menu
        String title = "===== The Sidequest =====";
        String startOption = (selected == Option.START) ? "> START <" : "  Start  ";
        String exitOption  = (selected == Option.EXIT)  ? "> EXIT <"  : "  Exit  ";

        // cálculo de posições centralizadas
        int titleX = (width - title.length()) / 2;
        int startX = (width - startOption.length()) / 2;
        int exitX  = (width - exitOption.length()) / 2;
        int centerY = height / 2;

        tg.putString(titleX, centerY - 4, title);
        tg.putString(startX, centerY, startOption);
        tg.putString(exitX, centerY + 2, exitOption);

        screen.refresh();
    }
}