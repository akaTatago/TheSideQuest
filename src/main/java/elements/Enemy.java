package elements;

import com.googlecode.lanterna.graphics.TextGraphics;
import model.Position;
import quests.Quest;

public class Enemy extends Element {
    private String name;

    public Enemy(int x, int y, String name) {
        Position pos = new Position(x,y);
        this.setPosition(pos);
        this.setSprite(new Sprite("E","#FF0000"));
        this.name = name;
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    @Override
    public void draw(TextGraphics graphics) {

    }
}
