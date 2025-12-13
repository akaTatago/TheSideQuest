package controller;

import model.InfoBar;

public class InfoBarController {
    private InfoBar infoBar;

    public InfoBarController(InfoBar infoBar) {
        this.infoBar = infoBar;
    }

    public void updateHealth(int delta) {
        infoBar.setHealth(infoBar.getHealth() + delta);
    }

    public void updateQuest(String quest) {
        infoBar.setQuest(quest);
    }
}
