package model.world;

import model.elements.Enemy;
import model.elements.Item;
import model.elements.obstacles.LockedDoor;
import model.elements.obstacles.Obstacle;
import model.elements.NPC;
import model.elements.obstacles.Wall;
import model.elements.obstacles.Water;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private int width;
    private int height;
    private List<Wall> walls;
    private List<Water> waters;
    private List<LockedDoor> lockedDoors;
    private List<Enemy> enemies;
    private List<NPC> npcs;

    public Room(int width, int height) {
        this.width = width;
        this.height = height;
        this.enemies = new ArrayList<>();
        this.npcs = new ArrayList<>();
        this.walls = createWalls(); // default walls (all around)
        this.waters = new ArrayList<>();
        this.lockedDoors = new ArrayList<>();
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
        return true; // Empty space
    }

    public String positionObstacle(int x, int y) {
        for (Wall wall : walls) {
            if (wall.getPosition().getX() == x && wall.getPosition().getY() == y) {
                return "wall"; // there is a wall at the desired pos
            }
        }
        for (Water water : waters) {
            if (water.getPosition().getX() == x && water.getPosition().getY() == y) {
                return "water"; // there is water at the desired pos
            }
        }
        for (LockedDoor lockedDoor : lockedDoors) {
            if (lockedDoor.getPosition().getX() == x && lockedDoor.getPosition().getY() == y) {
                return "lockedDoor"; // there is a lockedDoor at the desired pos
            }
        }
        return "empty";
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

    public List<Water> getWaters() {
        return this.waters;
    }

    public void setWaters(List<Water> waters) { this.waters = waters; }

    public List<LockedDoor> getLockedDoors() {
        return this.lockedDoors;
    }

    public void setLockedDoors(List<LockedDoor> lockedDoors) { this.lockedDoors = lockedDoors; }

    public void addEnemy(Enemy enemy){
        this.enemies.add(enemy);
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public void addNPC(NPC npc){ this.npcs.add(npc);}

    public List<NPC> getNPC() {
        return npcs;
    }
}
