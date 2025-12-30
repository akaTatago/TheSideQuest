package controller;

import game.Game;
import model.InfoBar;
import model.world.elements.item.Item;
import model.world.elements.player.PlayerCharacter;
import model.enums.Command;
import model.quests.Quest;

public class InfoBarController extends Controller<InfoBar> {
    private final PlayerCharacter player;
    private long removeRewardTime;

    public InfoBarController(InfoBar infoBar, PlayerCharacter player) {
        super(infoBar);
        this.player = player;
    }

    @Override
    public void update(Game game, Command command) {
        if (System.currentTimeMillis() > removeRewardTime && removeRewardTime != 0) {
            getModel().setLastReward(null);
        }

        getModel().setHealth(player.getHealth());

        Quest activeQuest = player.getActiveQuest();
        if (activeQuest != null) {
            getModel().setQuest(activeQuest);
            getModel().setLastReward(activeQuest.getReward());
            removeRewardTime = 0;
        } else {
            if (removeRewardTime == 0)
                removeRewardTime = System.currentTimeMillis() + 6000; // Show the quest's reward for 6 seconds
            getModel().clearQuest();
        }

        getModel().setHasLongSword(player.getInventory().hasItem(new Item("long sword")));
    }

}