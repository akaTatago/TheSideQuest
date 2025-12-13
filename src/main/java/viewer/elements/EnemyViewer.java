package viewer.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.Element;
import model.elements.Enemy;

public class EnemyViewer implements ElementViewer<Enemy> {

    @Override
    public void draw(Enemy enemy, TextGraphics graphics) {
        graphics.setForegroundColor(enemy.getSprite().getColor());

        if (enemy.getSprite().isBold()) {
            graphics.enableModifiers(SGR.BOLD);
        }
        if (enemy.getSprite().isItalic()) {
            graphics.enableModifiers(SGR.ITALIC);
        }

        graphics.putString(
                new TerminalPosition(enemy.getPosition().getX(), enemy.getPosition().getY()),
                enemy.getSprite().getSymbol()
        );

        graphics.clearModifiers();
    }
}
