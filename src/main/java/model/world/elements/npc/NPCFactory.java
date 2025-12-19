package model.world.elements.npc;

import model.world.elements.Sprite;
import model.quests.Quest;

public class NPCFactory {

    public static NPC createNPC(int x, int y, String name, Sprite sprite, Quest quest) {
        NPC npc = new NPC(x, y, name, quest);

        npc.setSprite(sprite);

        return npc;
    }
}