package viewer.elements;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.item.Item;

public class ItemViewer implements ElementViewer<Item> {

    @Override
    public void draw(Item item, TextGraphics graphics) {
        graphics.setForegroundColor(item.getSprite().getColor());
        graphics.putString(new TerminalPosition(item.getPosition().getX(), item.getPosition().getY()), item.getSprite().getSymbol());
    }
}
