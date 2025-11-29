package viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.obstacles.Wall;
import World.Room;
import viewer.elements.obstacles.WallViewer;

public class RoomViewer {
    private final Room room;

    public RoomViewer(Room room) {
        this.room = room;
    }

    public void draw(TextGraphics graphics) {
        // fundo
        graphics.fillRectangle(
                new com.googlecode.lanterna.TerminalPosition(0, 0),
                new com.googlecode.lanterna.TerminalSize(room.getWidth(), room.getHeight()),
                ' '
        );

        WallViewer wallViewer = new WallViewer();

        for (Wall wall : room.getWalls()) {
            wallViewer.draw(wall, graphics);
        }
    }
}
