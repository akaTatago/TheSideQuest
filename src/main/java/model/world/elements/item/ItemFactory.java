package model.world.elements.item;

import model.world.elements.Sprite;

public class ItemFactory {

    public static Item createItem(char code, int x, int y) {
        switch (code) {
            case 'C':
                return new Item(x, y, "coin", new Sprite("C", "#B58900"));

            case 'K':
                return new Item(x, y, "key", new Sprite("K", "#15b32d"));
            // EXAMPLE: code 'P' -> return new Item(x, y, "Potion", new Sprite("P", "#00FF00"));

            default:
                return null;
        }
    }
}