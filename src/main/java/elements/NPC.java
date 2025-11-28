package elements;

import model.Position;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import quests.Quest;

public class NPC extends Element {
    private String name;
    private Quest quest; // fixme should there be a 'default' "no-quest" value? (not just a string ofc)

    public NPC(int x, int y, String name) {
        Position pos = new Position(x,y);
        this.setPosition(pos);
        this.setSprite(new Sprite("N","#00FF00"));
        this.name = name;
    }

    public NPC(int x, int y, String name, Quest quest) {
        Position pos = new Position(x,y);
        this.setPosition(pos);
        this.setSprite(new Sprite("N","#00FF0F"));
        this.name = name;
        this.quest = quest;
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Quest getQuest() { return quest; }

    public void setQuest(Quest quest) { this.quest = quest; }

    public void draw(TextGraphics graphics) { // fixme copied from player just to 'test'
        graphics.setForegroundColor(getSprite().getColor());

        if(this.getSprite().isBold()){
            graphics.enableModifiers(SGR.BOLD);
        }
        if(this.getSprite().isItalic()){
            graphics.enableModifiers(SGR.ITALIC);
        }

        graphics.putString(new TerminalPosition(this.getPosition().getX(), this.getPosition().getY()), this.getSprite().getSymbol());
        graphics.clearModifiers();
    }
}


