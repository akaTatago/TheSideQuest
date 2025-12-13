package viewer.elements.obstacles;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.obstacles.Wall;

public class WallViewer {
    public void draw(Wall wall, TextGraphics graphics) {
        graphics.setForegroundColor(com.googlecode.lanterna.TextColor.ANSI.RED);
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(new TerminalPosition(wall.getPosition().getX(), wall.getPosition().getY()), "█");
        graphics.clearModifiers();
    }
}
