package model.quests;

import model.elements.enemy.Enemy;

public class HuntQuest extends Quest {
    private Enemy enemy;

    public HuntQuest(String title, String description, QuestState state, Reward reward, Enemy enemy) {
        super(title, description, state, null);
        this.enemy = enemy;
    }

    public HuntQuest(String title, String description, QuestState state, Enemy enemy) {
        this(title, description, state, null, enemy);
    }

    public HuntQuest(String title, String description, Reward reward, Enemy enemy) {
        this(title, description, QuestState.IN_PROGRESS, reward, enemy);
    }

    public HuntQuest(String title, String description, Enemy enemy) {
        this(title, description, QuestState.IN_PROGRESS, null, enemy);
    }

    public Enemy getEnemy() { return enemy; }

    public void setEnemy(Enemy enemy) { this.enemy = enemy; }
}
