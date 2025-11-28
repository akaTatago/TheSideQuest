package KeyHandler;

import model.Command;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import java.io.IOException;

public class KeyHandler {
    public Command handleKey(KeyStroke key, Screen screen) throws IOException {
        if (key.getKeyType() == KeyType.ArrowUp) return Command.UP;
        if (key.getKeyType() == KeyType.ArrowDown) return Command.DOWN;
        if (key.getKeyType() == KeyType.ArrowLeft) return Command.LEFT;
        if (key.getKeyType() == KeyType.ArrowRight) return Command.RIGHT;
        if (key.getKeyType() == KeyType.EOF) return Command.CLOSE_GAME;

        if (key.getKeyType() == KeyType.Character && key.getCharacter() != null) {
            char c = Character.toLowerCase(key.getCharacter());
            if (c == 'w') return Command.UP;
            if (c == 's') return Command.DOWN;
            if (c == 'a') return Command.LEFT;
            if (c == 'd') return Command.RIGHT;

            if (c == 'q') {
                screen.close(); // Clean exit
                System.out.println("Process finished with exit code 0");
            }
        }


        return Command.NONE;
    }
}
