package model.world.elements.enemy;
import com.googlecode.lanterna.TextColor;
import model.world.elements.Entity;
import model.world.elements.Health;
import model.world.elements.Position;
import model.world.elements.Sprite;
import model.world.elements.enemy.strategies.MoveStrategy;

public class Enemy extends Entity implements Health {
    private final EnemyType enemyType;
    private int damage;
    private MoveStrategy moveStrategy;
    private char dropItemCode;
    private double dropChance;
    private int health;
    private long lastMovementTime;
    private final Position spawnPosition;

    public Enemy(EnemyType enemyType, int x, int y, int health, int damage, MoveStrategy moveStrategy, char dropItemCode, double dropChance) {
        super(x, y);
        this.enemyType = enemyType;
        this.health = health;
        this.damage = damage;
        this.moveStrategy = moveStrategy;
        this.dropItemCode = dropItemCode;
        this.dropChance = dropChance;
        this.lastMovementTime = 0;
        this.spawnPosition = new Position(x, y);
    }

    public Enemy(EnemyType enemyType, int x, int y, int health, int damage, MoveStrategy moveStrategy, char dropItemCode, double dropChance, Sprite sprite) {
        this(enemyType, x, y, health, damage, moveStrategy, dropItemCode, dropChance);
        this.setSprite(sprite);
    }

    public EnemyType getEnemyType() {
        return enemyType;
    }
    public int getDamage() { return damage; }
    public MoveStrategy getMoveStrategy() { return moveStrategy; }
    public int getHealth() { return health;}
    public char getDropItemCode() { return dropItemCode; }
    public double getDropChance() { return dropChance; }
    public long getLastMovementTime() {
        return lastMovementTime;
    }
    public void setLastMovementTime(long time) {
        this.lastMovementTime = time;
    }
    public Position getSpawnPosition() {
        return spawnPosition;
    }

    @Override
    public void decreaseHealth(int amount) {
        this.health -= amount;
    }

    @Override
    public void heal(int amount) {
        this.health += amount;
    }

    public void updateColorByHealth() {
        int health = getHealth();
        String colorHex;

        if (health > 15) {
            colorHex = "#326627"; // verde
        } else if (health > 10) {
            colorHex = "#859900"; // verde amarelado
        } else if (health > 5) {
            colorHex = "#B58900"; // amarelo
        } else {
            colorHex = "#DC322F"; // vermelho
        }

        getSprite().setColor(TextColor.Factory.fromString(colorHex));
    }

    public boolean canMove(long currentTime) {
        return (currentTime - lastMovementTime) > enemyType.getMoveDelay();
    }

}