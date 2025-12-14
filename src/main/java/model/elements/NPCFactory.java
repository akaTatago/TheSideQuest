package model.elements;

import model.strategies.FollowStrategy;
import model.strategies.MoveStrategy;
// Importar outras estratégias se existirem (ex: PatrolStrategy para o 'N')

public class NPCFactory {

    public static NPC createNPC(char type, int x, int y) {
        switch (type) {
            case 'N':
                return createNPC(x, y);
            default:
                return null;
        }
    }

    public static NPC createNPC(int x, int y) {
        NPC npc = new NPC(x, y, "N");
        npc.setSprite(new Sprite("N", "#FF00FF"));
        return npc;
    }
}