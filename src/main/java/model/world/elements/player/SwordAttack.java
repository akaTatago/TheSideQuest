package model.world.elements.player;

import model.world.elements.Position;
import model.world.elements.Element;

import java.util.List;

public class SwordAttack extends Element {
    private int duration;
    private int damage;
    private boolean hasHit;
    private List<Position> affectedPositions;

    public SwordAttack(List<Position> pos) {
        super(pos.get(0).getX(), pos.get(0).getY());
        this.affectedPositions = pos;
        this.duration = 20;
        this.damage=5;
        this.hasHit = false;
    }

    public List<Position> getAffectedPositions() {
        return affectedPositions;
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
