package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.PlayerCharacter;
import model.elements.SwordAttack;

public class SwordAttackViewer {
    public void draw(SwordAttack attack, PlayerCharacter player, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.RED);

        graphics.enableModifiers(SGR.BOLD);

        int dx = attack.getPosition().getX() - player.getPosition().getX();
        int dy = attack.getPosition().getY() - player.getPosition().getY();

        String symbol = "*";
        if (dx != 0) symbol = "-"; // Horizontal
        if (dy != 0) symbol = "|"; // Vertical

        graphics.putString(new TerminalPosition(attack.getPosition().getX(), attack.getPosition().getY()), symbol);

        graphics.clearModifiers();
    }
}
