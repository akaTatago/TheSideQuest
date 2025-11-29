package model.quests;

import model.elements.Item;

public class FindQuest extends Quest {
    private Item item;

    public FindQuest(String description, int goal, int currentState, Item item) {
        super(description, goal, currentState);
        this.item = item;
    }

    public Item getItem() { return item; }

    public void setItem(Item item) { this.item = item; }
}
