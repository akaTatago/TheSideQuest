package model.elements;

public class ItemFactory {

    public static Item createItem(char code, int x, int y) {
        switch (code) {
            case 'C':
                return new Item(x, y, "Coin", new Sprite("C", "#FFD700"));

            // EXEMPLO case 'P': return new Item(x, y, "Potion", new Sprite("P", "#00FF00"));

            default:
                return null;
        }
    }
}