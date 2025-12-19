package model.world.elements;

public interface Health {
    int getHealth();
    void decreaseHealth(int amount);
    void heal(int amount);
}