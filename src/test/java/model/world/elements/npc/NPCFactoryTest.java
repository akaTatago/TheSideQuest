package model.world.elements.npc;

import model.quests.Quest;
import model.world.elements.Sprite;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class NPCFactoryTest {

    @Test
    void testCreateNPC() {
        // Arrange
        int x = 10;
        int y = 20;
        String name = "Elder";

        // Usamos Mocks para Sprite e Quest para isolar o teste da Fábrica
        Sprite mockSprite = Mockito.mock(Sprite.class);
        Quest mockQuest = Mockito.mock(Quest.class);

        // Act
        NPC result = NPCFactory.createNPC(x, y, name, mockSprite, mockQuest);

        // Assert
        Assertions.assertNotNull(result, "A fábrica não deve retornar null");

        // Verifica atributos básicos
        Assertions.assertEquals(x, result.getPosition().getX());
        Assertions.assertEquals(y, result.getPosition().getY());
        Assertions.assertEquals(name, result.getName());

        // Verifica se a Quest foi atribuída
        Assertions.assertEquals(mockQuest, result.getQuest());

        // Verifica o Sprite (Importante: garante que o setSprite foi chamado)
        Assertions.assertEquals(mockSprite, result.getSprite(), "O sprite do NPC deve ser o que foi passado à fábrica");
    }
}