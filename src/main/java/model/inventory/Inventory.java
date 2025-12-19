package model.inventory;

import model.world.elements.item.Item;

import java.util.*;

public class Inventory {
    private HashMap<Item, Integer> inventory;

    public Inventory() {
        inventory = new HashMap<>();
    }

    public boolean hasItem(Item item) {
        return inventory.containsKey(item);
    }

    public int getItemAmount(Item item) {
        return inventory.getOrDefault(item, 0);
        // if item in inventory: return amount
        // else: return 0
    }

    public void addItem(Item item, int amount) throws RuntimeException {
        if (amount < 0) throw new RuntimeException("Inventory ERR. amount needs to be positive");

        inventory.merge(item, amount, Integer::sum);
        // if inventory has item: add new amount
        // else: add new item to hashmap (with value amount)
    }

    public void removeItem(Item item, int amount) throws RuntimeException {
        if (amount < 0) throw new RuntimeException("Inventory ERR. amount needs to be positive");
        if (!inventory.containsKey(item)) throw new RuntimeException("Inventory ERR. item isn't present in inventory");

        int value = inventory.get(item);
        int newValue = value - amount;
        if (newValue < 0) throw new RuntimeException("Inventory ERR. can't remove more than what exists");
        else if (newValue == 0) {
            inventory.remove(item);
        } else {
            inventory.put(item, newValue);
        }
    }

    public void setRawInventory(Inventory inventory) {
        if (this.inventory.isEmpty() && !inventory.isEmpty()) {
            this.inventory = inventory.getRawInventory();
        }
    }

    public HashMap<Item, Integer> getRawInventory() {
        return inventory;
    }

    public void clearInventory() {
        inventory.clear();
    }

    public boolean isEmpty() {
        return inventory.isEmpty();
    }

    public List<AbstractMap.SimpleEntry<String, Integer>> enumerateItems() {
        List<AbstractMap.SimpleEntry<String, Integer>> list = new ArrayList<>();
        for (Map.Entry<Item, Integer> entry : inventory.entrySet()) {
            String name = entry.getKey().getName();
            int value = entry.getValue();
            list.add(new AbstractMap.SimpleEntry<>(name, value));
        }
        return list;
    }
}
