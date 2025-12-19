package model.world.elements.obstacles;

import com.googlecode.lanterna.TextColor;
import model.world.elements.item.Item;
import model.world.elements.Sprite;

public class LockedDoor extends Obstacle {
    private Item key;
    private boolean opened;
    private Sprite spriteOpened;

    // Default constructor
    public LockedDoor(int x, int y, Item key) {
        super(x, y, new Sprite());

        TextColor color = colorFromKey(key);
        setSprite(new Sprite("▓", color, null, false, false));
        spriteOpened = new Sprite("░", color, null, true, false);

        this.key = key;
        opened = false; // Default state
    }

//    // Other constructor
//    public LockedDoor(int x, int y, Item key, boolean opened) {
//        super(x, y, new Sprite());
//
//        TextColor color = colorFromKey(key);
//        setSprite(new Sprite("▓", color, null, true, false));
//        spriteOpened = new Sprite("░", color, null, false, false);
//
//        this.key = key;
//        this.opened = opened;
//    }

    private static TextColor colorFromKey(Item key) {
        String name = key.getName();
        String color = name.split(" ")[0].toLowerCase();
        return switch (color) {
            case "black"   -> TextColor.ANSI.BLACK;
            case "red"     -> TextColor.ANSI.RED;
            case "green"   -> TextColor.ANSI.GREEN;
            case "yellow"  -> TextColor.ANSI.YELLOW;
            case "blue"    -> TextColor.ANSI.BLUE;
            case "magenta" -> TextColor.ANSI.MAGENTA;
            case "cyan"    -> TextColor.ANSI.CYAN;
            case "white"   -> TextColor.ANSI.WHITE;
            default        -> TextColor.ANSI.DEFAULT;
        };
    }

    public void setKey(Item key) {
        this.key = key;
    }

    public Item getKey() {
        return this.key;
    }

    public boolean isOpen() {
        return opened;
    }

    public void setOpened(boolean opened) {
        this.opened = opened;
    }

    public Sprite getSpriteOpened() {
        return spriteOpened;
    }

    public void setSpriteOpened(Sprite spriteOpened) {
        this.spriteOpened = spriteOpened;
    }
}
