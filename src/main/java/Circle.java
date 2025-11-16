import java.awt.Graphics;
import java.awt.Color;

public class Circle {
    private int x;
    private int y;
    private Color color;
    private int diameter;

    //public Circle(int x, int y, Color color, int radius) {
    //    this.x = x;
    //    this.y = y;
    //    this.color = color;
    //    this.diameter = radius * 2;
    //}

    public Circle(int x, int y, Color color, int tileSize) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.diameter = tileSize;
    }

    public void drawSelf(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, diameter, diameter);
    }

    public void moveSelf(int dX, int dY) {
        x += dX;
        y += dY;
    }
}
