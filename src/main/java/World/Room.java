package World;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.obstacles.Wall;
import viewer.elements.obstacles.WallViewer;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private int width;
    private int height;
    private List<Wall> walls;

    public Room(int width, int height) {
        this.width = width;
        this.height = height;
        this.walls = createWalls();
    }

    private List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        // paredes horizontais (topo e fundo)
        for (int c = 0; c < width; c++) {
            walls.add(new Wall(c, 0));
            walls.add(new Wall(c, height - 1));
        }

        // paredes verticais (laterais)
        for (int r = 1; r < height - 1; r++) {
            walls.add(new Wall(0, r));
            walls.add(new Wall(width - 1, r));
        }

        return walls;
    }

    public boolean isPositionFree(int x, int y) {
        for (Wall wall : walls) {
            if (wall.getPosition().getX() == x && wall.getPosition().getY() == y) {
                return false; // há uma parede aqui
            }
        }
        return true; // espaço livre
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void draw(TextGraphics graphics) {
        // fundo branco
        graphics.setBackgroundColor(TextColor.Factory.fromString("#FFFFFF"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(width, height), ' ');

        WallViewer wallViewer = new WallViewer();

        // desenha todas as paredes
        for (Wall wall : walls) {
            wallViewer.draw(wall, graphics);
        }
    }
}
