package model.quests;

public class Quest {
    private String description;
    private int goal;
    private int currentState;

    public Quest(String description, int goal, int currentState) {
        this.description = description;
        this.goal = goal;
        this.currentState = currentState;
    }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public int getGoal() { return goal; }

    public void setGoal(int goal) { this.goal = goal; }

    public int getCurrentState() { return currentState; }

    public void setCurrentState(int currentState) { this.currentState = currentState; }
}
