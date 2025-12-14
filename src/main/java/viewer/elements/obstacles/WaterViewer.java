package viewer.elements.obstacles;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.obstacles.Water;

public class WaterViewer extends ObstacleViewer<Water> {

    public void draw(Water water, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#0000FF")); //blue
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(
                new TerminalPosition(water.getPosition().getX(), water.getPosition().getY()), "█");

        graphics.clearModifiers();
    }
}
