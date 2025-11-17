import java.awt.*;

public class Player extends Character {
    GamePanel gamePanel;
    KeyHandler keyHandler;

    public Player(int x, int y, int speed, String spriteLocation, String name, GamePanel gamePanel, KeyHandler keyHandler) {
        super(x, y, speed, spriteLocation, name);
        this.gamePanel = gamePanel;
        this.keyHandler = keyHandler;
    }

    public void update() {
        int speed = getSpeed();
        if (keyHandler.upPressed) {
            moveY(-speed);
        }
        if (keyHandler.downPressed) {
            moveY(speed);
        }
        if (keyHandler.leftPressed) {
            moveX(-speed);
        }
        if (keyHandler.rightPressed) {
            moveX(speed);
        }
    }

    public void draw(Graphics2D g2) {
        if (sprite == null) { loadImage(); }

        int tileSize = gamePanel.getTileSize();
        g2.drawImage(sprite, getX(), getY(), tileSize, tileSize, null);

        // outline
        g2.setColor(Color.RED);
        g2.drawRect(getX(), getY(), tileSize, tileSize);
    }
}
