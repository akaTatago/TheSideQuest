package model;

import com.googlecode.lanterna.TextColor;

public class OptionButton {
    private String name;
    private TextColor color;
    private TextColor selectedColor;

    public OptionButton(String name, TextColor color, TextColor selectedColor) {
        this.name = name;
        this.color = color;
        this.selectedColor = selectedColor;
    }

    public String getName() {
        return name;
    }

    public TextColor getColor() {
        return color;
    }

    public TextColor getSelectedColor() {
        return selectedColor;
    }
}
