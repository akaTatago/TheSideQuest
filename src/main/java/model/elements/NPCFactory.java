package model.elements;

import model.quests.Quest;

public class NPCFactory {

    public static NPC createNPC(int x, int y, String name, Quest quest) {
        NPC npc = new NPC(x, y, name, quest);

        String lowerName = name.toLowerCase();

        if (lowerName.equals("batman")) {
            npc.setSprite(new Sprite("H", "#000000"));
        }
        else if (lowerName.equals("robin")) {
            npc.setSprite(new Sprite("R", "#FF0000"));
        }

        return npc;
    }
}