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
import model.world.elements.obstacles.Wall;
import model.world.elements.obstacles.Water;
import model.world.Room;
import viewer.elements.EnemyViewer;
import viewer.elements.ItemViewer;
import viewer.elements.obstacles.LockedDoorViewer;
import viewer.elements.NPCViewer;
import viewer.elements.obstacles.WallViewer;
import viewer.elements.obstacles.WaterViewer;

public class RoomViewer {
    private final Room room;

    public RoomViewer(Room room) {
        this.room = room;
    }

    public void draw(TextGraphics graphics) {
        // fundo branco
        graphics.setBackgroundColor(TextColor.Factory.fromString("#FFFFFF"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(room.getWidth(), room.getHeight()), ' ');


        for (Obstacle obs : room.getObstacles()) {
            if (obs instanceof Wall) {
                new WallViewer().draw((Wall) obs, graphics);
            }
            else if (obs instanceof Water) {                                  //draw obstacles
                new WaterViewer().draw((Water) obs, graphics);
            }
            else if (obs instanceof LockedDoor) {
                new LockedDoorViewer().draw((LockedDoor) obs, graphics);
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
