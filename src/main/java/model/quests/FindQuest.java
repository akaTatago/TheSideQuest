package model.quests;

import model.world.elements.item.Item;
import model.Inventory;

public class FindQuest extends Quest {
    private Item item;
    private int amountLeft;

    public FindQuest(String title, String description, QuestState state, Reward reward, Item item, int amount) {
        super(title, description, state, reward);
        this.item = item;
        this.amountLeft = amount;
    }

    public FindQuest(String title, String description, QuestState state, Item item, int amount) {
        this(title, description, state, null, item, amount);
    }

    public FindQuest(String title, String description, Reward reward, Item item, int amount) {
        this(title, description, QuestState.IN_PROGRESS, reward, item, amount);
    }

    public FindQuest(String title, String description, Item item, int amount) {
        this(title, description, QuestState.IN_PROGRESS, null, item, amount);
    }

    public Item getItem() { return item; }

    public void setItem(Item item) { this.item = item; }

    public int getAmountLeft() {
        return amountLeft;
    }

    public void nextState(Inventory inventory) {
        if (getCurrentState() == QuestState.UNASSIGNED) {
            if(inventory.getItemAmount(item) >= amountLeft){
                amountLeft = 0;
                if (hasReward())
                    setCurrentState(QuestState.CLAIM_REWARD);
                else
                    setCurrentState(QuestState.TALK_TO_NPC);
                return;
            }else{
                amountLeft -= inventory.getItemAmount(item);
            }

            setCurrentState(QuestState.IN_PROGRESS);

            return;
        }
        if (getCurrentState() == QuestState.IN_PROGRESS) {
            if (hasReward())
                setCurrentState(QuestState.CLAIM_REWARD);
            else
                setCurrentState(QuestState.TALK_TO_NPC);
            return;
        }
        if (getCurrentState() == QuestState.CLAIM_REWARD || getCurrentState() == QuestState.TALK_TO_NPC) {
            setCurrentState(QuestState.COMPLETED);
        }
    }

    public void collectedItem(){
        if (getCurrentState() != QuestState.IN_PROGRESS) return;
        amountLeft--;
        if (amountLeft == 0) {
            nextState();
        }
    }

    @Override
    public String objective() {
        return amountLeft + "x " + item.getName() + (amountLeft > 1 ? "s" : "");
    }

    @Override
    public String toString() {
        if (amountLeft > 0)
            return "FindQuest: Find " + amountLeft + " " + item.getName() + (amountLeft > 1 ? "s" : "") + ".";
        else
            return "FindQuest: " + super.objective();
    }
}