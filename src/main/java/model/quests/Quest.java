package model.quests;

public class Quest {
    private String title;
    private String description;
    private QuestState currentState;
    private Reward reward;

    public Quest(String title, String description, QuestState state, Reward reward) {
        this.title = title;
        this.description = description;
        this.currentState = state;
        this.reward = reward;
    }

    public Quest(String title, String description, QuestState state) {
        this(title, description, state, null);
    }

    public Quest(String title, String description, Reward reward) {
        this(title, description, QuestState.IN_PROGRESS, reward);
    }

    public Quest(String title, String description) {
        this(title, description, QuestState.IN_PROGRESS, null);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public QuestState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(QuestState currentState) {
        this.currentState = currentState;
    }

    public boolean hasReward() {
        return reward != null;
    }

    public Reward getReward() {
        return reward;
    }

    public void setReward(Reward reward) {
        this.reward = reward;
    }
}
