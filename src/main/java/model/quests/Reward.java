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
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof Reward reward) {
            return reward.amount == this.amount &&
                    reward.item.equals(this.item);
        }
        return false;
    }

    @Override
    public String toString() {
        if (item == null || amount == 0) { return ""; }
        return amount + " " + item.getName();
    }
}
