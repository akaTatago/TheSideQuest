package model.world;

import model.elements.Enemy;
import model.elements.NPC;
import model.elements.obstacles.Wall;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private int width;
    private int height;
    private List<Wall> walls;
    private List<Enemy> enemies;
    private List<NPC> npcs;

    public Room(int width, int height) {
        this.width = width;
        this.height = height;
        this.enemies = new ArrayList<>();
        this.npcs = new ArrayList<>();
        this.walls = createWalls(); // default walls (all around)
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
                return false; // há uma parede aqui
            }
        }
        for (NPC npc: npcs) {
            if (npc.getPosition().getX() == x && npc.getPosition().getY() == y) {
                return false; // há um npc aqui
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

    public void setWalls(List<Wall> walls) { this.walls = walls; }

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
