package model.world.elements.npc;

import model.world.elements.Position;
import model.world.elements.Entity;
import model.world.elements.HasInventory;
import model.world.elements.player.PlayerCharacter;
import model.world.elements.Sprite;
import model.inventory.Inventory;
import model.quests.FindQuest;
import model.quests.Quest;
import model.quests.QuestState;
import model.quests.Reward;

public class NPC extends Entity implements HasInventory {
    private String name;
    private Quest quest;
    private boolean questGiven = false;
    private final Inventory inventory;

    public NPC(int x, int y, String name, Quest quest) {
        super(x, y);
        this.setPosition(new Position(x,y));
        this.setSprite(new Sprite("N", "#00FF00"));
        this.inventory = new Inventory();
        this.name = name;
        this.quest = quest;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    public void interact(PlayerCharacter player) {
        if (quest == null) { return; }

        QuestState questState = quest.getCurrentState();

        if (questState == QuestState.COMPLETED) {
            System.out.println(name + ": Ja completaste a minha quest");
            return;
        }

        if (player.getActiveQuest() == null) {
            System.out.println(name + ": Ajuda-me na minha quest - " + quest.getDescription());

            if(quest instanceof FindQuest findQuest) {
                findQuest.nextState(player.getInventory());
            }
            else{
                quest.nextState();
            }

            player.setActiveQuest(quest);
            this.questGiven = true;
        } else {
            if (player.getActiveQuest().equals(quest)) {


                if (questState == QuestState.IN_PROGRESS) {
                    System.out.println(name + ": Já tens a minha quest");
                    return;
                }

                if (questState == QuestState.TALK_TO_NPC || questState == QuestState.CLAIM_REWARD) {
                    System.out.println(name + ": OBRIGADO! ");
                    if (questState == QuestState.CLAIM_REWARD) {
                        System.out.println(name + ": Aqui tens a tua recompensa! ");
                        Reward reward = quest.getReward();
                        player.getInventory().addItem(reward.getItem(), reward.getAmount());
                    }
                    quest.nextState(); //FIXME save!
                    player.setActiveQuest(null);
                }
            } else {
                System.out.println(name + ": Ja tens uma quest");
            }
        }
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public boolean hasQuest() {
        return quest != null;
    }

    public Quest getQuest() { return quest; }

    public void setQuest(Quest quest) { this.quest = quest; }
}


