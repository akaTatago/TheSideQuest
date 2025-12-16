package model.elements;
import model.strategies.MoveStrategy;

public class Enemy extends Entity {
    private int damage;
    private MoveStrategy moveStrategy;
    private char dropItemCode;
    private double dropChance;

    public Enemy(int x, int y, int health, int damage, MoveStrategy moveStrategy, char dropItemCode, double dropChance) {
        super(x, y, health);
        this.damage = damage;
        this.moveStrategy = moveStrategy;
        this.dropItemCode = dropItemCode;
        this.dropChance = dropChance;
    }

    public int getDamage() { return damage; }
    public MoveStrategy getMoveStrategy() { return moveStrategy; }
    public int getHealth() { return health;}
    public char getDropItemCode() { return dropItemCode; }
    public double getDropChance() { return dropChance; }
}