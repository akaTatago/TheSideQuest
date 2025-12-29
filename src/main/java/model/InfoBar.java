package model;

import model.quests.Quest;

public class InfoBar {
    private int health;
    private Quest quest;

    public InfoBar(int health, Quest quest) {
        this.health = health;
        this.quest = quest;
    }

    public InfoBar(int health) {
        this(health, null);
    }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public Quest getQuest() { return quest; }
    public void setQuest(Quest quest) { this.quest = quest; }
    public void clearQuest() {
        this.quest = null;
    }
}