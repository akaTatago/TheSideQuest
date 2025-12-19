package model.quests;

import model.elements.Item;

public class FindQuest extends Quest {
    private Item item;

    public FindQuest(String title, String description, QuestState state, Reward reward, Item item) {
        super(title, description, state, reward);
        this.item = item;
    }

    public FindQuest(String title, String description, QuestState state, Item item) {
        this(title, description, state, null, item);
    }

    public FindQuest(String title, String description, Reward reward, Item item) {
        this(title, description, QuestState.IN_PROGRESS, reward, item);
    }

    public FindQuest(String title, String description, Item item) {
        this(title, description, QuestState.IN_PROGRESS, null, item);
    }

    public Item getItem() { return item; }

    public void setItem(Item item) { this.item = item; }
}
