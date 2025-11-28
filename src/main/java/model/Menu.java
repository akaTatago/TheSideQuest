package model;

import java.util.List;

public abstract class Menu implements Model{
    protected List<OptionButton> options;
    protected OptionButton selectedButton;

    public List<OptionButton> getOptions() {
        return options;
    }

    public OptionButton getSelectedButton() {
        return selectedButton;
    }
}
