package controller;

import model.Game;
import model.InfoBar;
import model.elements.PlayerCharacter;
import model.enums.Command;
import model.quests.Quest;

public class InfoBarController extends Controller<InfoBar> {
    private final PlayerCharacter player;

    public InfoBarController(InfoBar infoBar, PlayerCharacter player) {
        super(infoBar);
        this.player = player;
    }

    @Override
    public void update(Game game, Command command) {
        getModel().setHealth(player.getHealth());

        Quest activeQuest = player.getActiveQuest();
        if (activeQuest != null) {
            getModel().setQuest(activeQuest.getDescription());
        } else {
            getModel().setQuest("NO QUESTS");
        }
    }

}