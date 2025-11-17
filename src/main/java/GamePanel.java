import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GamePanel extends JPanel implements Runnable {
    final private int originalTileSize = 16; // tiles of dimension 16 by 16 (px)
    private int scale;
    private int tileSize; // originalTileSize * scale

    private int screenColumns; // number of tiles horizontally
    private int screenRows; // number of tiles vertically
    private int screenWidth; // screenColumns * tileSize (px)
    private int screenHeight; // screenRows * tileSize (px)     // resolution

    private int ticks; // target fps
    private List<Double> lastFrameIntervals = new ArrayList<>();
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
            update();  // Update "objects" information, such as positions //FIXME correct all game "speed" | this function need to be called less times (I'm not sure how to explain) | or remove this "feature"
            repaint(); // Draw new frame

            try {
                double remainingTime = (nextDrawTime - System.nanoTime()) / 1000000; // time left after drawing everything in ms
                if (remainingTime < 0) { // if update() and repaint() took more time than "expected" | bad performance | etc
                    remainingTime = 0;
                    lastFrameIntervals.add(interval - remainingTime);
                }
                else { lastFrameIntervals.add(interval); }
                if (lastFrameIntervals.size() > 10) { lastFrameIntervals.removeFirst(); } // keep only a small amount of intervals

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

        fpsCounter(g2, getWidth() - 140, 30, 30);

        g2.dispose(); //saves memory? | check later!
    }

    private void fpsCounter(Graphics2D g2, int x, int y, int size) {
        double avgFps = 0;
        for (Double d : lastFrameIntervals) { avgFps += d; }
        if (!lastFrameIntervals.isEmpty()) {
            avgFps = avgFps / lastFrameIntervals.size();
            avgFps = avgFps / 1000000000.0;
            avgFps = 1.0 / avgFps;
            avgFps = Math.floor(avgFps);
        }

        g2.setColor(Color.BLACK);
        g2.setRenderingHint( RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Font font = new Font("Monotype", Font.PLAIN, size);
        g2.setFont(font);
        g2.drawString("FPS: " + avgFps, x+1, y);
        g2.drawString("FPS: " + avgFps, x-1, y);
        g2.drawString("FPS: " + avgFps, x, y+1);
        g2.drawString("FPS: " + avgFps, x, y-1);
        g2.setColor(Color.WHITE);
        g2.drawString("FPS: " + avgFps, x, y);
    }
}