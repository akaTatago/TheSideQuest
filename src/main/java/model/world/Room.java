package model.world;

import model.world.elements.Element;
import model.world.elements.Position;
import model.world.elements.enemy.Enemy;
import model.world.elements.item.Item;
import model.world.elements.npc.NPC;
import model.world.elements.obstacles.*;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private Position roomID;
    private int width;
    private int height;
    private List<Obstacle> obstacles;
    private List<Enemy> enemies;
    private List<NPC> npcs;
    private List<Item> items;

    public Room(int width, int height, int roomX, int roomY) {
        this.width = width;
        this.height = height;
        this.enemies = new ArrayList<>();
        this.npcs = new ArrayList<>();
        this.obstacles = createWalls();
        this.roomID = new Position(roomX, roomY);
        this.items = new ArrayList<>();
    }

    public Room(int width, int height) {
        this(width, height, -1, -1);
    }

    private List<Obstacle> createWalls() {
        List<Obstacle> walls = new ArrayList<>();

        // paredes horizontais (topo e fundo)
        for (int c = 0; c < width; c++) {
            walls.add(new Wall(c, 0));
            walls.add(new Wall(c, height - 1 ));
        }

        // paredes verticais (laterais)
        for (int r = 1; r < height - 1 ; r++) {
            walls.add(new Wall(0, r));
            walls.add(new Wall(width - 1, r));
        }

        return walls;
    }

    public boolean isPositionFree(int x, int y) {
        for (Obstacle o : obstacles) {
            if (o.getPosition().getX() == x && o.getPosition().getY() == y) {
                if(o instanceof LockedDoor lockedDoor) {             // there is an obstacle at the desired pos
                    return lockedDoor.isOpen();
                }
                return false;
            }
        }
        for (NPC npc: npcs) {
            if (npc.getPosition().getX() == x && npc.getPosition().getY() == y) {
                return false; // há um npc aqui
            }
        }
        for (Enemy enemy : enemies) {
            if (enemy.getPosition().getX() == x && enemy.getPosition().getY() == y) {
                return false;
            }
        }

        return true; // Empty space
    }

    public Element positionElement(int x, int y) {

        for (Obstacle o : obstacles) {
            if (o.getPosition().getX() == x && o.getPosition().getY() == y) {
                return o;
            }
        }

        for (Enemy enemy : enemies) {
            if (enemy.getPosition().getX() == x && enemy.getPosition().getY() == y) {
                return enemy;
            }
        }

        for (NPC npc : npcs) {
            if (npc.getPosition().getX() == x && npc.getPosition().getY() == y) {
                return npc;
            }
        }

        return new EmptySpace(x, y);
    }

    public Obstacle positionObstacle(int x, int y) {

        for (Obstacle o : obstacles) {
            if (o.getPosition().getX() == x && o.getPosition().getY() == y) {
                return o;
            }
        }

        return new EmptySpace(x, y);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public List<Obstacle> getObstacles() {
        return this.obstacles;
    }

    public void addObstacle(Obstacle obstacle) {
        this.obstacles.add(obstacle);
    }

    public void setObstacles(List<Obstacle> obstacles) {
        this.obstacles = obstacles;
    }

    public void addObstacles(List<Obstacle> obstacles) {
        this.obstacles.addAll(obstacles);
    }

    public void addLockedDoors(List<LockedDoor> lockedDoors) {
        this.obstacles.addAll(lockedDoors);
    }

    public void addEnemy(Enemy enemy){
        this.enemies.add(enemy);
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public Position getRoomID() {
        return roomID;
    }

    public void setRoomID(Position roomID) {
        this.roomID = roomID;
    }

    public List<Item> getItems() {return items;}

    public void setItems(List<Item> items) { this.items = items; }

     public void addItem(Item item) {this.items.add(item);}

    public void removeItem(Item item) {this.items.remove(item);}

    public void addNPC(NPC npc){ this.npcs.add(npc);}

    public List<NPC> getNPC() {
        return npcs;
    }

    public NPC getNPCAt(int x, int y) {
        for (NPC npc : npcs) {
            if (npc.getPosition().getX() == x && npc.getPosition().getY() == y) {
                return npc;
            }
        }
        return null;
    }
}
