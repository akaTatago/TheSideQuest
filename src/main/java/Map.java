import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
//import java.net.URL;
import java.util.Objects;

public class Map {
    private int offsetX;
    private int offsetY;
    private String spriteLocation;
    public BufferedImage sprite;
    GamePanel gamePanel;
    KeyHandler keyHandler;

    public Map(int offsetX, int offsetY, String spriteLocation, GamePanel gamePanel, KeyHandler keyHandler) {
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.spriteLocation = spriteLocation;
        this.gamePanel = gamePanel;
        this.keyHandler = keyHandler;
    }

    public int getOffsetX() { return offsetX; }
    public int getOffsetY() { return offsetY; }
    // public int getPos() { } | create a class position?

    public void setOffsetX(int offsetX) { this.offsetX = offsetX; }
    public void setOffsetY(int offsetY) { this.offsetY = offsetY; }

    public void moveX(int dX) { this.offsetX = this.offsetX + dX; }
    public void moveY(int dY) { this.offsetY = this.offsetY + dY; }
    public void move(int dX, int dY) { this.offsetX = this.offsetX + dX; this.offsetY = this.offsetY + dY; }

    public int getWidth() { return sprite.getWidth() * gamePanel.getScale(); }
    public int getHeight() { return sprite.getHeight() * gamePanel.getScale(); }

    public String getSpriteLocation() {
        return spriteLocation;
    }

    public void setSpriteLocation(String spriteLocation) {
        this.spriteLocation = spriteLocation;
    }

    public void loadImage() {
        try {
//            URL url = getClass().getResource(spriteLocation);
//            System.out.println("URL = " + url);

            sprite = ImageIO.read(
                    Objects.requireNonNull(getClass().getResource(spriteLocation))
            );
        } catch (IOException e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }

    public void draw(Graphics2D g2) {
        if (sprite == null) { loadImage(); }

        int scale = gamePanel.getScale();

        g2.drawImage(sprite, getOffsetX(), getOffsetY(), sprite.getWidth() * scale, sprite.getHeight() * scale, null);
    }
}