package model.elements;

import model.Position;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.inventory.Inventory;
import model.quests.Quest;

public class NPC extends Entity implements HasInventory {
    private String name;
    private Quest quest;
    private boolean questGiven = false;
    private final Inventory inventory;

    public NPC(int x, int y, String name, Quest quest) {
        super(x, y);
        this.setPosition(new Position(x,y));
        this.setSprite(new Sprite("N", "#00FF00"));
        this.inventory = new Inventory();
        this.name = name;
        this.quest = quest;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    public void interact(PlayerCharacter player) {
        if (quest == null) {
            System.out.println(name + ": Ja completaste a minha quest");
            return;
        }

        if (questGiven) {
            System.out.println(name + ": Já tens a minha quest");
            return;
        }

        if (player.getActiveQuest() == null) {
            System.out.println(name + ": Ajuda-me na minha quest - " + quest.getDescription());
            player.setActiveQuest(quest);
            this.questGiven = true;
        } else {
            System.out.println(name + ": Ja tens outra quest");
        }
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public boolean hasQuest() {
        return quest != null;
    }

    public Quest getQuest() { return quest; }

    public void setQuest(Quest quest) { this.quest = quest; }
}


