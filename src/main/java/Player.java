import java.awt.*;

public class Player extends Character {
    GamePanel gamePanel;
    KeyHandler keyHandler;
    Map map;

    public Player(int x, int y, int speed, String spriteLocation, String name, GamePanel gamePanel, KeyHandler keyHandler, Map map) {
        super(x, y, speed, spriteLocation, name);
        this.gamePanel = gamePanel;
        this.keyHandler = keyHandler;
        this.map = map;
    }

    public void update() {
        int speed = getSpeed();

        if (keyHandler.shiftPressed) {
            speed *= 2;
        }

        if (keyHandler.upPressed) {
            if (getY() - speed <= gamePanel.getTileSize()) {
                if ((-map.getOffsetY()) <= 0) {
                    map.setOffsetY(0);
                    if (getY() - speed <= 0) {
                        setY(0);
                    } else {
                        moveY(-speed);
                    }
                }
                else {
                    map.moveY(speed);
                }
            } else {
                moveY(-speed);
            }
        }
        if (keyHandler.downPressed) {
            if (getY() + speed >= gamePanel.getHeight() - gamePanel.getTileSize()*2) {
                if ((-map.getOffsetY()) + gamePanel.getHeight() >= map.getHeight()) {
                    map.setOffsetY( - map.getHeight() + gamePanel.getHeight());
                    if (getY() + speed >= gamePanel.getHeight() - gamePanel.getTileSize()) {
                        setY(gamePanel.getHeight() - gamePanel.getTileSize());
                    } else {
                        moveY(speed);
                    }
                }
                else {
                    map.moveY(-speed);
                }
            } else {
                moveY(speed);
            }
        }
        if (keyHandler.leftPressed) {
            if (getX() - speed <= gamePanel.getTileSize()) {
                if ((-map.getOffsetX()) <= 0) {
                    map.setOffsetX(0);
                    if (getX() - speed <= 0) {
                        setX(0);
                    } else {
                        moveX(-speed);
                    }
                }
                else {
                    map.moveX(speed);
                }
            } else {
                moveX(-speed);
            }
        }
        if (keyHandler.rightPressed) {
            if (getX() + speed >= gamePanel.getWidth() - gamePanel.getTileSize()*2) {
                if ((-map.getOffsetX()) + gamePanel.getWidth() >= map.getWidth()) {
                    map.setOffsetX( - map.getWidth() + gamePanel.getWidth());
                    if (getX() + speed >= gamePanel.getWidth() - gamePanel.getTileSize()) {
                        setX(gamePanel.getWidth() - gamePanel.getTileSize());
                    } else {
                        moveX(speed);
                    }
                }
                else {
                    map.moveX(-speed);
                }
            } else {
                moveX(speed);
            }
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
