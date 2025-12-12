package model.elements;

public class SwordAttack extends Element{
    private int duration;

    public SwordAttack(int x, int y) {
        super(x, y);
        this.duration = 25;
    }

    public void decreaseDuration() {
        duration--;
    }

    public boolean isActive() {
        return duration > 0;
    }
}
