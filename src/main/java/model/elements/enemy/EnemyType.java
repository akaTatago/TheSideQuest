package model.elements.enemy;

public enum EnemyType {
    ZOMBIE("Z"),
    SNIPER("S");

    private final String symbol;

    EnemyType(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }
}
