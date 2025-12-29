package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.Position;
import model.world.elements.player.PlayerCharacter;
import model.world.elements.player.SwordAttack;

public class SwordAttackViewer {
    public void draw(SwordAttack attack, PlayerCharacter player, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#DC322F"));
        graphics.enableModifiers(SGR.BOLD);

        for (Position pos : attack.getAffectedPositions()) {

            int dx = pos.getX() - player.getPosition().getX();
            int dy = pos.getY() - player.getPosition().getY();

            String symbol = "";
            if (Math.abs(dx) > 0 && dy == 0) symbol = "-"; // Horizontal
            if (Math.abs(dy) > 0 && dx == 0) symbol = "|"; // Vertical

            graphics.putString(new TerminalPosition(pos.getX(), pos.getY()), symbol);
        }

        graphics.clearModifiers();
    }
}