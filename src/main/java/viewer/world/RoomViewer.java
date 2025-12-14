package viewer.world;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.elements.Enemy;
import model.elements.NPC;
import model.elements.obstacles.Wall;
import model.world.Room;
import viewer.elements.EnemyViewer;
import viewer.elements.NPCViewer;
import viewer.elements.obstacles.WallViewer;

public class RoomViewer {
    private final Room room;

    public RoomViewer(Room room) {
        this.room = room;
    }

    public void draw(TextGraphics graphics) {
        // fundo branco
        graphics.setBackgroundColor(TextColor.Factory.fromString("#FFFFFF"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(room.getWidth(), room.getHeight()), ' ');

        WallViewer wallViewer = new WallViewer();

        // desenha todas as paredes
        for (Wall wall : room.getWalls()) {
            wallViewer.draw(wall, graphics);
        }

        EnemyViewer enemyViewer = new EnemyViewer();
        for (Enemy enemy : room.getEnemies()) {
            enemyViewer.draw(enemy, graphics);
        }

        NPCViewer npcViewer = new NPCViewer();
        for (NPC npc : room.getNPC()) {
            npcViewer.draw(npc, graphics);
        }
    }
}
