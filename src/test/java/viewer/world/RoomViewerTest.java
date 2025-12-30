package viewer.world;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.quests.Quest;
import model.world.Room;
import model.world.elements.Sprite;
import model.world.elements.enemy.Enemy;
import model.world.elements.enemy.EnemyFactory;
import model.world.elements.enemy.EnemyType;
import model.world.elements.enemy.strategies.MoveStrategy;
import model.world.elements.item.Item;
import model.world.elements.npc.NPC;
import model.world.elements.obstacles.LockedDoor;
import model.world.elements.obstacles.Obstacle;
import org.junit.jupiter.api.Test;
import viewer.elements.EnemyViewer;
import viewer.elements.ItemViewer;
import viewer.elements.NPCViewer;
import viewer.elements.obstacles.LockedDoorViewer;
import viewer.elements.obstacles.ObstacleViewer;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

class RoomViewerTest {

    @Test
    void testDrawBackground() {

        Room mockRoom = mock(Room.class);
        TextGraphics mockGraphics = mock(TextGraphics.class);


        when(mockRoom.getWidth()).thenReturn(10);
        when(mockRoom.getHeight()).thenReturn(10);

        when(mockRoom.getObstacles()).thenReturn(Collections.emptyList());
        when(mockRoom.getItems()).thenReturn(Collections.emptyList());
        when(mockRoom.getEnemies()).thenReturn(Collections.emptyList());
        when(mockRoom.getNPC()).thenReturn(Collections.emptyList());


        RoomViewer roomViewer = new RoomViewer(mockRoom);
        roomViewer.draw(mockGraphics);


        verify(mockGraphics).setBackgroundColor(any(TextColor.class));
        verify(mockGraphics).fillRectangle(any(TerminalPosition.class), any(TerminalSize.class), eq(' '));
    }

    @Test
    void testDrawLoopsExecute() {
        Room room = mock(Room.class);
        TextGraphics graphics = mock(TextGraphics.class);

        Sprite dummySprite = new Sprite("X", TextColor.ANSI.WHITE);

        Obstacle obstacle = new Obstacle(0, 0) {
            @Override
            public Sprite getSprite() { return dummySprite; }
        };

        Item mockKey = mock(Item.class);
        when(mockKey.getName()).thenReturn("red key");
        LockedDoor door = new LockedDoor(0, 0, mockKey) {
            @Override
            public Sprite getSprite() { return dummySprite; }
        };

        Item item = new Item("item") {
            @Override
            public Sprite getSprite() { return dummySprite; }
        };

        Enemy enemy = EnemyFactory.createEnemy(EnemyType.ZOMBIE, 2, 2);
        enemy = new Enemy(
                enemy.getEnemyType(),
                enemy.getPosition().getX(),
                enemy.getPosition().getY(),
                enemy.getHealth(),
                enemy.getDamage(),
                enemy.getMoveStrategy(),
                enemy.getDropItemCode(),
                enemy.getDropChance(),
                dummySprite
        );

        NPC npc = new NPC(3, 3, "NPC", mock(Quest.class)) {
            @Override
            public Sprite getSprite() { return dummySprite; }
        };

        when(room.getObstacles()).thenReturn(List.of(obstacle, door));
        when(room.getItems()).thenReturn(List.of(item));
        when(room.getEnemies()).thenReturn(List.of(enemy));
        when(room.getNPC()).thenReturn(List.of(npc));
        when(room.getWidth()).thenReturn(5);
        when(room.getHeight()).thenReturn(5);

        RoomViewer viewer = new RoomViewer(room);
        viewer.draw(graphics);

        verify(graphics).setBackgroundColor(any());
        verify(graphics).fillRectangle(any(), any(), eq(' '));
    }

}