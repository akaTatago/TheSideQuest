package model.elements;

public class PlayerCharacter extends EntityWithInventory {
    private int attackCooldown;

    public PlayerCharacter(int x, int y) {
        super(x, y, 5);
        this.setSprite(new Sprite("#","#000000"));
        this.attackCooldown = 0;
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
}

