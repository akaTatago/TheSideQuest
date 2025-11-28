package elements;

import model.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

public abstract class Element {
    private Position position;
    private Sprite sprite;

    public Element() {
        this.position = new Position(0, 0);
    }

    public Element(int x, int y) {
        this.position = new Position(x, y);
    }

    public Element(int x, int y, Sprite sprite) {
        this.position = new Position(x, y);
        this.sprite = sprite;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    public abstract void draw(TextGraphics graphics);
}

