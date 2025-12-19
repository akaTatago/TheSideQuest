package model.world.elements;

import com.googlecode.lanterna.TextColor;

public class Sprite {
    private String symbol;
    private TextColor color;
    private TextColor backgroundColor;
    private boolean bold;
    private boolean italic;

    public Sprite() {
        this.symbol = "#";
        this.color = TextColor.Factory.fromString("#FFFFFF");
        this.backgroundColor = null;
        this.bold = false;
        this.italic = false;
    }

    public Sprite(String symbol, String colorHex) {
        this.symbol = symbol;
        this.color = TextColor.Factory.fromString(colorHex);
        this.backgroundColor = null;
        this.bold = false;
        this.italic = false;
    }

    public Sprite(String symbol, TextColor color) {
        this.symbol = symbol;
        this.color = color;
        this.backgroundColor = null;
        this.bold = false;
        this.italic = false;
    }

    public Sprite(String symbol, String colorHex, TextColor backgroundColorHex, boolean bold, boolean italic) {
        this.symbol = symbol;
        this.color = TextColor.Factory.fromString(colorHex);
        this.backgroundColor = backgroundColorHex;
        this.bold = bold;
        this.italic = italic;
    }

    public Sprite(String symbol, TextColor color, TextColor backgroundColorHex, boolean bold, boolean italic) {
        this.symbol = symbol;
        this.color = color;
        this.backgroundColor = backgroundColorHex;
        this.bold = bold;
        this.italic = italic;
    }

    // Getters
    public String getSymbol() {
        return symbol;
    }

    public TextColor getColor() {
        return color;
    }

    public TextColor getBackgroundColor() {
        return backgroundColor;
    }

    public boolean isBold() {
        return bold;
    }

    public boolean isItalic() {
        return italic;
    }

    // Setters
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setColor(TextColor color) {
        this.color = color;
    }

    public void setBackgroundColor(TextColor backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public void setBold(boolean bold) {
        this.bold = bold;
    }

    public void setItalic(boolean italic) {
        this.italic = italic;
    }
}
