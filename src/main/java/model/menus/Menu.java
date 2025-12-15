package model.menus;

import model.OptionButton;

import java.util.List;

public abstract class Menu{
    protected List<String> title;
    protected List<OptionButton> options;
    protected int selectedButtonIndex;
    protected OptionButton selectedButton;

    public Menu(List<String> title) {
        this.title = title;
        this.selectedButtonIndex = 0;
    }

    public List<String> getTitle() {
        return title;
    }

    public List<OptionButton> getOptions() {
        return options;
    }

    public OptionButton getSelectedButton() {
        return selectedButton;
    }

    public void setSelectedButton(int i) {
        this.selectedButtonIndex = i;
        this.selectedButton = options.get(selectedButtonIndex);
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
