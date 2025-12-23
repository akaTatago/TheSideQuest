package viewer.elements.obstacles;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.obstacles.Hole;

public class HoleViewer extends ObstacleViewer<Hole> {

    @Override
    public void draw(Hole hole, TextGraphics graphics) {
        graphics.setForegroundColor(hole.getSprite().getColor()); // red
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(
                new TerminalPosition(hole.getPosition().getX(), hole.getPosition().getY()), hole.getSprite().getSymbol());

        graphics.clearModifiers();
    }
}
