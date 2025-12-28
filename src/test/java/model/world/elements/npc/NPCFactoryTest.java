package model.world.elements.npc;

import model.quests.Quest;
import model.world.elements.Sprite;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class NPCFactoryTest {

    @Test
    void testCreateNPC() {

        int x = 10;
        int y = 20;
        String name = "Elder";

        Sprite mockSprite = Mockito.mock(Sprite.class);
        Quest mockQuest = Mockito.mock(Quest.class);

        NPC result = NPCFactory.createNPC(x, y, name, mockSprite, mockQuest);


        Assertions.assertNotNull(result, "A fábrica não deve retornar null");


        Assertions.assertEquals(x, result.getPosition().getX());
        Assertions.assertEquals(y, result.getPosition().getY());
        Assertions.assertEquals(name, result.getName());

        Assertions.assertEquals(mockQuest, result.getQuest());


        Assertions.assertEquals(mockSprite, result.getSprite(), "O sprite do NPC deve ser o que foi passado à fábrica");
    }
}