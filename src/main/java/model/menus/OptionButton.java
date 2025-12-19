package model.menus;

import com.googlecode.lanterna.TextColor;

public class OptionButton {
    private String name;
    private TextColor color;
    private TextColor selectedColor;
    private boolean selectable;

    public OptionButton(String name, TextColor color, TextColor selectedColor) {
        this.name = name;
        this.color = color;
        this.selectedColor = selectedColor;
        this.selectable = true;
    }

    public OptionButton(String name, TextColor color, TextColor selectedColor, boolean selectable) {
        this.name = name;
        this.color = color;
        this.selectedColor = selectedColor;
        this.selectable = selectable;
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

    public boolean isSelectable() {
        return selectable;
    }

    public void setSelectable(boolean selectable) {
        this.selectable = selectable;
    }
}
