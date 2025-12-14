package model;

public class InfoBar {
    private int health;
    private String quest;

    public InfoBar(int health, String quest) {
        this.health = health;
        this.quest = quest;
    }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }

    public String getQuest() { return quest; }
    public void setQuest(String quest) { this.quest = quest; }
}
