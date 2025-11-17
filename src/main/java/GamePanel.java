import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {
    final private int originalTileSize = 16; // tiles of dimension 16 by 16 (px)
    private int scale;
    private int tileSize; // originalTileSize * scale

    private int screenColumns; // number of tiles horizontally
    private int screenRows; // number of tiles vertically
    private int screenWidth; // screenColumns * tileSize (px)
    private int screenHeight; // screenRows * tileSize (px)     // resolution

    private int ticks; // "fps"
    Thread gameThread;

    KeyHandler keyHandler = new KeyHandler();

    Map map = new Map(0, 0, "example_map_02_16.png", this, keyHandler);

    Player player = new Player(100, 100, 4, "example_01_16.png", "NAME-HERE", this, keyHandler, map);
    // Default (starting) position, speed, etc for player

    public GamePanel(int scale, int screenColumns, int screenRows, int ticks) {
        this.scale = scale;
        tileSize = originalTileSize * this.scale;

        this.screenColumns = screenColumns;
        this.screenRows = screenRows;
        screenWidth = this.screenColumns * tileSize;
        screenHeight = this.screenRows * tileSize;

        this.ticks = ticks;

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true); // may increase performance | check later!

        this.addKeyListener(keyHandler);
        this.setFocusable(true);
    }

    public int getTicks() {
        return ticks;
    }

    public void setTicks(int ticks) {
        this.ticks = ticks;
    }

    public int getScale() { return scale; }

    public void setScale(int scale) { this.scale = scale; }

    public int getTileSize() { return tileSize; }

    public void setTileSize(int tileSize) { this.tileSize = tileSize; }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double interval = 1000000000.0 / ticks;
        double nextDrawTime = System.nanoTime() + interval;

        while (gameThread != null) {
            update();  // Update "objects" information, such as positions
            repaint(); // Draw new frame

            try {
                double remainingTime = (nextDrawTime - System.nanoTime()) / 1000000; // time left after drawing everything in ms
                if (remainingTime < 0) { remainingTime = 0; } // if update() and repaint() took more time than "expected"

                Thread.sleep((long) remainingTime); // Thread.sleep accepts (only) time in ms

                nextDrawTime = System.nanoTime() + interval;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void update() {
        player.update();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        //Circle c = new Circle(player.getX(), player.getY(), Color.BLUE, tileSize);
        //c.drawSelf(g);
        map.draw(g2);
        player.draw(g2);
        g2.dispose(); //saves memory? | check later!
    }
}