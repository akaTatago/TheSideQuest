package viewer.elements.obstacles;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.obstacles.Wall;

public class WallViewer extends ObstacleViewer<Wall> {

    public void draw(Wall wall, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FF0000")); // vermelho
        graphics.enableModifiers(SGR.BOLD); // negrito
        graphics.putString(
                new TerminalPosition(wall.getPosition().getX(), wall.getPosition().getY()), "█");
    }
}