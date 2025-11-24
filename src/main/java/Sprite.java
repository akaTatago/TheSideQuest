import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.terminal.swing.TerminalScrollController;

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

    public String getSymbol() {
        return symbol;
    }

    public TextColor getColor() {
        return color;
    }

    public boolean isBold() {
        return bold;
    }

    public boolean isItalic() {
        return italic;
    }
}