import com.googlecode.lanterna.*;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Wall extends Element {

    // Constructor
    public Wall(int x, int y) {
        super(x, y);
    }

    //draw
    @Override
    public void draw(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FF0000")); // amarelo
        graphics.enableModifiers(SGR.BOLD); // negrito
        graphics.putString(
                new TerminalPosition(getPosition().getX(), getPosition().getY()), "█");
    }
}