package model.world;

import model.Position;
import model.elements.Enemy;
import model.elements.Item;
import model.elements.obstacles.*;
import model.elements.NPC;
import java.util.ArrayList;
import java.util.List;

public class Room {
    private Position roomID;
    private int width;
    private int height;
    private List<Wall> walls;
    private List<Water> waters;
    private List<LockedDoor> lockedDoors;
    private List<Enemy> enemies;
    private List<NPC> npcs;
    private List<Item> items;

    public Room(int width, int height) {
        this.width = width;
        this.height = height;
        this.enemies = new ArrayList<>();
        this.npcs = new ArrayList<>();
        this.walls = createWalls(); // default walls (all around)
        this.waters = new ArrayList<>();
        this.lockedDoors = new ArrayList<>();
        this.roomID = new Position(-1, -1);
        this.items = new ArrayList<>();
    }

    public Room(int width, int height, int roomX, int roomY) {
        this.width = width;
        this.height = height;
        this.enemies = new ArrayList<>();
        this.walls = createWalls(); // default walls (all around)
        this.waters = new ArrayList<>();
        this.lockedDoors = new ArrayList<>();
        this.roomID = new Position(roomX, roomY);
        this.items = new ArrayList<>();
    }

    private List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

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
        for (Wall wall : walls) {
            if (wall.getPosition().getX() == x && wall.getPosition().getY() == y) {
                return false; // there is a wall at the desired pos
            }
        }
        for (NPC npc: npcs) {
            if (npc.getPosition().getX() == x && npc.getPosition().getY() == y) {
                return false; // há um npc aqui
            }
        }
        for (Water water : waters) {
            if (water.getPosition().getX() == x && water.getPosition().getY() == y) {
                return false; // there is water at the desired pos
            }
        }
        for (LockedDoor lockedDoor : lockedDoors) {
            if (lockedDoor.getPosition().getX() == x && lockedDoor.getPosition().getY() == y) {
                // there is a door at the desired pos
                return lockedDoor.isOpen(); // return door state
            }
        }

        for (Enemy enemy : enemies) {
            if (enemy.getPosition().getX() == x && enemy.getPosition().getY() == y) {
                return false;
            }
        }

        return true; // Empty space
    }

// Em model/world/Room.java

    public Obstacle positionObstacle(int x, int y) {
        for (Wall wall : walls) {
            if (wall.getPosition().getX() == x && wall.getPosition().getY() == y) return wall;
        }

        for (LockedDoor lockedDoor : lockedDoors) {
            if (lockedDoor.getPosition().getX() == x && lockedDoor.getPosition().getY() == y) {
                return lockedDoor;
            }
        }

        for (Water water : waters) {
            if (water.getPosition().getX() == x && water.getPosition().getY() == y) return water;
        }

        for (Enemy enemy : enemies) {
            if (enemy.getPosition().getX() == x && enemy.getPosition().getY() == y) {
                return new Wall(x, y);
            }
        }
        for (NPC npc : npcs) {
            if (npc.getPosition().getX() == x && npc.getPosition().getY() == y) {
                return new Wall(x, y);
            }
        }

        return new EmptySpace(x, y);
    }

    public LockedDoor positionLockedDoor(int x, int y) {
        for (LockedDoor lockedDoor : lockedDoors) {
            if (lockedDoor.getPosition().getX() == x && lockedDoor.getPosition().getY() == y) {
                return lockedDoor; // there is a lockedDoor at the desired pos
            }
        }
        return new LockedDoor(-1, -1, new Item("err"));
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public List<Wall> getWalls() {
        return this.walls;
    }

    public void setWalls(List<Wall> walls) { this.walls = walls; }

    public void addWall(Wall wall) {
        this.walls.add(wall);
    }

    public List<Water> getWaters() {
        return this.waters;
    }

    public void setWaters(List<Water> waters) { this.waters = waters; }

    public void addWater(Water water) {
        this.waters.add(water);
    }

    public List<LockedDoor> getLockedDoors() {
        return this.lockedDoors;
    }

    public void setLockedDoors(List<LockedDoor> lockedDoors) { this.lockedDoors = lockedDoors; }

    public void addLockedDoor(LockedDoor lockedDoor) {
        this.lockedDoors.add(lockedDoor);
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
