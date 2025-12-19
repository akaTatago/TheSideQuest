package model.world.elements.enemy;

public enum EnemyType {
    ZOMBIE("Z", "#326627", 20, 1, 0.2, 'C', 750),
    SCOUT("S", "#326627", 15, 1, 0.2, 'C', 400);

    private final String symbol;
    private final String color;
    private final int health;
    private final int damage;
    private final double dropChance;
    private final char dropItemCode;
    private final long moveDelay;

    EnemyType(String symbol, String color, int health, int damage, double dropChance, char dropItemCode, long moveDelay) {
        this.symbol = symbol;
        this.color = color;
        this.health = health;
        this.damage = damage;
        this.dropChance = dropChance;
        this.dropItemCode = dropItemCode;
        this.moveDelay = moveDelay;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getColor() {
        return color;
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public double getDropChance() {
        return dropChance;
    }

    public char getDropItemCode() {
        return dropItemCode;
    }

    public long getMoveDelay() {
        return moveDelay;
    }
}
