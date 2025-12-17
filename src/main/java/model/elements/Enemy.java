package model.elements;
import com.googlecode.lanterna.TextColor;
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

    public void updateColorByHealth() {
        int health = getHealth();
        String colorHex;

        if (health > 15) {
            colorHex = "#326627"; // verde
        } else if (health > 10) {
            colorHex = "#A3C940"; // verde amarelado
        } else if (health > 5) {
            colorHex = "#FFA500"; // amarelo
        } else {
            colorHex = "#FF5733"; // vermelho
        }

        getSprite().setColor(TextColor.Factory.fromString(colorHex));
    }

}