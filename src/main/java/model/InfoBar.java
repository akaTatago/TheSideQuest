package model;

import model.quests.Quest;
import model.quests.Reward;

public class InfoBar {
    private int health;
    private Quest quest;
    private boolean hasLongSword;
    private Reward lastReward;

    public InfoBar(int health, Quest quest, boolean hasLongSword, Reward lastReward) {
        this.health = health;
        this.quest = quest;
        this.hasLongSword = hasLongSword;
        this.lastReward = lastReward;
    }

    public InfoBar(int health, Quest quest, boolean hasLongSword) {
        this(health, quest, hasLongSword, null);
    }

    public InfoBar(int health, Quest quest) {
        this(health, quest, false);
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

    public boolean hasLongSword() {
        return hasLongSword;
    }
    public void setHasLongSword(boolean hasLongSword) {
        this.hasLongSword = hasLongSword;
    }

    public Reward getLastReward() {
        return lastReward;
    }
    public void setLastReward(Reward lastReward) {
        this.lastReward = lastReward;
    }
    public boolean hadAReward() {
        return lastReward != null;
    }
}