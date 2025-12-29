package model.quests;

import model.world.elements.enemy.EnemyType;

public class HuntQuest extends Quest {
    private EnemyType enemyType;
    private int number;

    public HuntQuest(String title, String description, QuestState state, Reward reward, EnemyType enemyType, int number) {
        super(title, description, state, reward);
        this.enemyType = enemyType;
        this.number = number;
    }

    public HuntQuest(String title, String description, QuestState state, EnemyType enemyType, int number) {
        this(title, description, state, null, enemyType, number);
    }

    public HuntQuest(String title, String description, Reward reward, EnemyType enemyType, int number) {
        this(title, description, QuestState.IN_PROGRESS, reward, enemyType, number);
    }

    public HuntQuest(String title, String description, EnemyType enemyType, int number) {
        this(title, description, QuestState.IN_PROGRESS, null, enemyType, number);
    }

    public HuntQuest(String title, String description, Reward reward, EnemyType enemyType) {
        this(title, description, QuestState.IN_PROGRESS, reward, enemyType, 1);
    }

    public HuntQuest(String title, String description, EnemyType enemyType) {
        this(title, description, QuestState.IN_PROGRESS, null, enemyType, 1);
    }

    public EnemyType getEnemyType() {
        return enemyType;
    }

    public void setEnemyType(EnemyType enemyType) {
        this.enemyType = enemyType;
    }

    public int getAmountLeft() {
        return number;
    }

    public void killedEnemy() {
        if (getCurrentState() != QuestState.IN_PROGRESS) return;
        number--;
        if (number == 0) {
            nextState();
        }
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public String objective() {
        return number + "x " + enemyType + (number > 1 ? "S" : "");
    }

    @Override
    public String toString() {
        if (number > 0)
            return "HuntQuest: Kill " + number + " " + enemyType + (number > 1 ? "S" : "") + ".";
        else
            return "HuntQuest: " + super.objective();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof HuntQuest other)) return false;

        if (!super.equals(other)) return false;

        if (number != other.number) return false;
        return enemyType == other.enemyType;
    }
}