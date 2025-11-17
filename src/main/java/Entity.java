import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
//import java.net.URL;
import java.util.Objects;

public class Entity {
    private int x;
    private int y;
    private int speed;
    private String spriteLocation;
    public BufferedImage sprite;

    public Entity(int x, int y, int speed, String spriteLocation) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.spriteLocation = spriteLocation;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    // public int getPos() { } | create a class position?

    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }

    public void moveX(int dX) { this.x = this.x + dX; }
    public void moveY(int dY) { this.y = this.y + dY; }
    public void move(int dX, int dY) { this.x = this.x + dX; this.y = this.y + dY; }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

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
}
