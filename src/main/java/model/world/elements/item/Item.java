package model.world.elements.item;
import model.world.elements.Element;
import model.world.elements.Sprite;

import java.util.Objects;

public class Item extends Element {
    private String name;

    public Item (String name) {
        this.name = name;
    }

    public Item (int x, int y, String name, Sprite sprite) {
        super(x, y, sprite);
        this.name = name;
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public boolean equals(Object object) {
        return object instanceof Item item && name.equals(item.name);
    }

    public int hashCode() {
        return Objects.hash(name);
    }
}
