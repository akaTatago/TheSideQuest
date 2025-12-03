package model;

import java.util.List;

public abstract class Menu{
    protected List<OptionButton> options;
    protected int selectedButtonIndex;
    protected OptionButton selectedButton;

    public List<OptionButton> getOptions() {
        return options;
    }

    public OptionButton getSelectedButton() {
        return selectedButton;
    }

    public void setSelectedButtonNext() {
        if(selectedButtonIndex < options.size()-1){
            this.selectedButton = options.get(selectedButtonIndex+1);
            selectedButtonIndex++;
        }
    }

    public void setSelectedButtonPrevious() {
        if(selectedButtonIndex > 0){
            this.selectedButton = options.get(selectedButtonIndex-1);
            selectedButtonIndex--;
        }
    }
}
