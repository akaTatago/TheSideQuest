package controller;

import game.Game;
import model.InfoBar;
import model.world.elements.item.Item;
import model.world.elements.player.PlayerCharacter;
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
            getModel().setQuest(activeQuest);
        } else {
            getModel().clearQuest();
        }

        getModel().setHasLongSword(player.getInventory().hasItem(new Item("long sword")));
    }

}