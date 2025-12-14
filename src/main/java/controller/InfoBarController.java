package controller;

import model.Game;
import model.InfoBar;
import model.elements.PlayerCharacter;
import model.enums.Command;

public class InfoBarController extends Controller<InfoBar> {
    private final PlayerCharacter player;

    public InfoBarController(InfoBar infoBar, PlayerCharacter player) {
        super(infoBar);
        this.player = player;
    }

    @Override
    public void update(Game game, Command command) {
        getModel().setHealth(player.getHealth());
    }

    /*public void updateQuest(String newQuest) {
        getModel().setQuest(newQuest);                  IMPLEMENTAR CLASSE QUEST PRIMEIRO
    }*/
}