package viewer.elements.obstacles;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.Element;
import model.elements.obstacles.LockedDoor;
import model.elements.obstacles.Wall;

public class LockedDoorViewer extends ObstacleViewer<LockedDoor> {

    public void draw(LockedDoor lockedDoor, TextGraphics graphics) {
        if (!lockedDoor.isOpen()) {
            graphics.setForegroundColor(lockedDoor.getSprite().getColor()); // brown-ish
            graphics.enableModifiers(SGR.BOLD);
            graphics.putString(
                    new TerminalPosition(lockedDoor.getPosition().getX(), lockedDoor.getPosition().getY()), lockedDoor.getSprite().getSymbol());

            graphics.clearModifiers();
        }
    }
}
