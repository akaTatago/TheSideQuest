package model.world.elements.player;

import model.world.elements.Entity;
import model.world.elements.HasInventory;
import model.world.elements.Health;
import model.world.elements.Sprite;
import model.inventory.Inventory;
import model.quests.Quest;

import java.util.ArrayList;
import java.util.List;

public class PlayerCharacter extends Entity implements HasInventory, Health {
    private final Inventory inventory;
    private int health;
    private int attackCooldown;
    private Quest activeQuest;
    private List<Quest> completedQuests;

    public PlayerCharacter(int x, int y) {
        super(x, y);
        this.setSprite(new Sprite("#","#000000"));
        this.inventory = new Inventory();
        this.health = 5;
        this.attackCooldown = 0;
        this.completedQuests = new ArrayList<>();
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public void decreaseHealth(int amount) {
        this.health -= amount;
        if (this.health < 0) this.health = 0;
    }

    @Override
    public void heal(int amount) {
        this.health += amount;
    }

    public int getAttackCooldown() {
        return attackCooldown;
    }

    public void setAttackCooldown(int attackCooldown) {
        this.attackCooldown = attackCooldown;
    }

    public void decreaseCooldown() {
        if (attackCooldown > 0) {
            attackCooldown--;
        }
    }

    public boolean canAttack() {
        return attackCooldown == 0;
    }

    public Quest getActiveQuest() { return activeQuest; }
    public void setActiveQuest(Quest quest) { this.activeQuest = quest; }

    public List<Quest> getCompletedQuests() {
        return completedQuests;
    }
}

