package model.elements;
import model.strategies.MoveStrategy;

public class Enemy extends Entity {
    private int damage;
    private MoveStrategy moveStrategy;

    public Enemy(int x, int y, int health, int damage, MoveStrategy moveStrategy) {
        super(x, y, health);
        this.damage = damage;
        this.moveStrategy = moveStrategy;
    }

    public int getDamage() { return damage; }
    public MoveStrategy getMoveStrategy() { return moveStrategy; }
    public int getHealth() { return health;}
}