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
        int selectedButtonIndex_temp = selectedButtonIndex;
        OptionButton selectedButton_temp = selectedButton;

        // Look for the next selectable button
        while(selectedButtonIndex_temp < options.size()-1){
            selectedButton_temp = options.get(selectedButtonIndex_temp + 1);
            selectedButtonIndex_temp++;

            if (selectedButton_temp.isSelectable()) break;
        }

        // If there are no more selectable buttons, don't change the current selectedButton
        if (selectedButton_temp.isSelectable()) {
            this.selectedButton = selectedButton_temp;
            selectedButtonIndex = selectedButtonIndex_temp;
        }
    }

    public void setSelectedButtonPrevious() {
        int selectedButtonIndex_temp = selectedButtonIndex;
        OptionButton selectedButton_temp = selectedButton;

        // Look for the previous selectable button
        while (selectedButtonIndex_temp > 0){
            selectedButton_temp = options.get(selectedButtonIndex_temp - 1);
            selectedButtonIndex_temp--;

            if (selectedButton_temp.isSelectable()) break;
        }

        // If there are no more selectable buttons, don't change the current selectedButton
        if (selectedButton_temp.isSelectable()) {
            this.selectedButton = selectedButton_temp;
            selectedButtonIndex = selectedButtonIndex_temp;
        }
    }

    public int getSelectedButtonIndex() {
        return selectedButtonIndex;
    }
}
