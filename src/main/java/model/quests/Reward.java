package model.quests;

import model.world.elements.item.Item;

public class Reward {
    private final Item item;
    private final int amount;

    public Reward(Item item, int amount) {
        this.item = item;
        this.amount = amount;
    }

    public Item getItem() {
        return item;
    }

    public int getAmount() {
        return amount;
    }

    @Override
    public boolean equals(Object obj) { // fixme might not be used
        return obj instanceof Reward
                reward && (reward.amount == amount && reward.item == item);
    }
}
