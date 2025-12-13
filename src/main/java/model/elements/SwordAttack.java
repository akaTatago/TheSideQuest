package model.elements;

public class SwordAttack extends Element{
    private int duration;
    private int damage;
    private boolean hasHit;

    public SwordAttack(int x, int y) {
        super(x, y);
        this.duration = 25;
        this.damage=5;
        this.hasHit = false;
    }

    public void decreaseDuration() {
        duration--;
    }

    public boolean isActive() {
        return duration > 0;
    }

    public int getDamage() {
        return damage;
    }

    public boolean hasHit() {
        return hasHit;
    }

    public void setHasHit(boolean hasHit) {
        this.hasHit = hasHit;
    }
}
