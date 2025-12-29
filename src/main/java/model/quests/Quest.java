package model.quests;

public class Quest {
    private String title;
    private String description;
    private QuestState currentState;
    private Reward reward;
    private String ownerName;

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

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void nextState() {
        if (currentState == QuestState.UNASSIGNED) {
            currentState = QuestState.IN_PROGRESS;
            return;
        }
        if (currentState == QuestState.IN_PROGRESS) {
            if (hasReward())
                currentState = QuestState.CLAIM_REWARD;
            else
                currentState = QuestState.TALK_TO_NPC;
            return;
        }
        if (currentState == QuestState.CLAIM_REWARD || currentState == QuestState.TALK_TO_NPC) {
            currentState = QuestState.COMPLETED;
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof Quest quest) {
            return  quest.getTitle().equals(title) &&
                    quest.getDescription().equals(description) &&
                    quest.getCurrentState() == currentState;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Quest: " + objective() + ".";
    }

    public String objective() {
        if (currentState == QuestState.UNASSIGNED)
            return "The quest was not assigned yet.";

        if (currentState == QuestState.IN_PROGRESS)
            return title;

        if (currentState == QuestState.CLAIM_REWARD)
            return "Claim your reward with " + ownerName + "!";

        if (currentState == QuestState.TALK_TO_NPC)
            return "Go talk with " + ownerName + ".";

        if (currentState == QuestState.COMPLETED)
            return "The quest has been completed.";

        return "err?";
    }
}