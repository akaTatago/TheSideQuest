package viewer.world;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.world.elements.enemy.Enemy;
import model.world.elements.item.Item;
import model.world.elements.obstacles.LockedDoor;
import model.world.elements.npc.NPC;
import model.world.elements.obstacles.Obstacle;
import model.world.Room;
import viewer.elements.EnemyViewer;
import viewer.elements.ItemViewer;
import viewer.elements.obstacles.LockedDoorViewer;
import viewer.elements.NPCViewer;
import viewer.elements.obstacles.ObstacleViewer;

public class RoomViewer {
    private final Room room;

    public RoomViewer(Room room) {
        this.room = room;
    }

    public void draw(TextGraphics graphics) {
        // White background
        graphics.setBackgroundColor(TextColor.Factory.fromString("#FDF6E3"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(room.getWidth(), room.getHeight()), ' ');

        ObstacleViewer obsViewer = new ObstacleViewer();
        LockedDoorViewer lockedDoorViewer = new LockedDoorViewer();

        for (Obstacle obs : room.getObstacles()) {
            if (obs instanceof LockedDoor lockedDoor) {
                  lockedDoorViewer.draw(lockedDoor, graphics);
            }
            else{
                obsViewer.draw(obs, graphics);
            }
        }

        // Draw all the items
        ItemViewer itemViewer = new ItemViewer();
        for (Item item : room.getItems()) {
            itemViewer.draw(item, graphics);
        }

        // Draw all the enemies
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
