package model.quests;

import model.elements.Enemy;

public class HuntQuest extends Quest {
    private Enemy enemy; // fixme should it be (just) its name instead?

    public HuntQuest(String description, int goal, int currentState, Enemy enemy) {
        super(description, goal, currentState);
        this.enemy = enemy;
    }

    public Enemy getEnemy() { return enemy; }

    public void setEnemy(Enemy enemy) { this.enemy = enemy; }
}
