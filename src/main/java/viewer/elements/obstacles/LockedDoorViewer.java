package viewer.elements.obstacles;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.Sprite;
import model.world.elements.obstacles.LockedDoor;

public class LockedDoorViewer extends ObstacleViewer<LockedDoor> {

    public void draw(LockedDoor lockedDoor, TextGraphics graphics) {
        Sprite sprite = lockedDoor.getSprite();
        Sprite spriteOpened = lockedDoor.getSpriteOpened();
        graphics.setForegroundColor(sprite.getColor());

        if (lockedDoor.isOpen()) {
            if (spriteOpened.isBold()) graphics.enableModifiers(SGR.BOLD);
            if (spriteOpened.isItalic()) graphics.enableModifiers(SGR.ITALIC);
            graphics.putString( new TerminalPosition(
                            lockedDoor.getPosition().getX(),
                            lockedDoor.getPosition().getY()),
                            spriteOpened.getSymbol());

        } else {
            if (sprite.isBold()) graphics.enableModifiers(SGR.BOLD);
            if (sprite.isItalic()) graphics.enableModifiers(SGR.ITALIC);
            graphics.putString( new TerminalPosition(
                            lockedDoor.getPosition().getX(),
                            lockedDoor.getPosition().getY()),
                            sprite.getSymbol());
        }

        graphics.clearModifiers();
    }
}
