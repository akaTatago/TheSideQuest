package viewer.elements.obstacles;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.obstacles.Obstacle;
import viewer.elements.ElementViewer;

public class ObstacleViewer<T extends Obstacle> implements ElementViewer<T> {

    public void draw(Obstacle obs, TextGraphics graphics) {
        graphics.setForegroundColor(obs.getSprite().getColor());
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(
                new TerminalPosition(obs.getPosition().getX(), obs.getPosition().getY()), obs.getSprite().getSymbol());

        graphics.clearModifiers();
    }
}

