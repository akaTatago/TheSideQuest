package model.elements;

public class Item extends Element{
    private String name;

    public Item (String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }
}
